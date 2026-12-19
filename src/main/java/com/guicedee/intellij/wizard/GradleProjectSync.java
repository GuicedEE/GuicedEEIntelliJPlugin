// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import com.intellij.openapi.components.Service;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.startup.ProjectActivity;
import com.intellij.openapi.vfs.VirtualFile;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.plugins.gradle.service.project.open.GradleProjectImportUtil;
import org.jetbrains.plugins.gradle.settings.GradleSettings;

import java.util.LinkedHashSet;
import java.util.Set;

@Service(Service.Level.PROJECT)
public final class GradleProjectSync {
    private final CoroutineScope scope;
    private final Set<VirtualFile> pendingRoots = new LinkedHashSet<>();
    private boolean started;

    GradleProjectSync(CoroutineScope scope) {
        this.scope = scope;
    }

    synchronized void linkAfterStartup(Project project, VirtualFile root) {
        if (started) {
            linkAndSync(project, root);
        } else {
            pendingRoots.add(root);
        }
    }

    private synchronized void start(Project project) {
        started = true;
        pendingRoots.forEach(root -> linkAndSync(project, root));
        pendingRoots.clear();
    }

    private void linkAndSync(Project project, VirtualFile root) {
        BuildersKt.launch(scope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT,
                (coroutineScope, continuation) -> {
                    if (project.isDisposed() || !root.isValid()
                            || GradleSettings.getInstance(project).getLinkedProjectSettings(root.getPath()) != null) {
                        return Unit.INSTANCE;
                    }
                    return GradleProjectImportUtil.linkAndSyncGradleProject(project, root, continuation);
                });
    }

    public static final class Startup implements ProjectActivity {
        @Override
        public Object execute(@NotNull Project project, @NotNull Continuation<? super Unit> continuation) {
            project.getService(GradleProjectSync.class).start(project);
            return Unit.INSTANCE;
        }
    }
}
