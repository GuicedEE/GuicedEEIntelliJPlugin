// Copyright 2000-2026 JetBrains s.r.o. and contributors. Use of this source code is governed by the Apache 2.0 license.
package com.guicedee.intellij.guice.constants;

import java.util.Collection;
import java.util.List;

public final class GuiceAnnotations {

    private GuiceAnnotations() {}

    public static final String INJECT = "com.google.inject.Inject";
    public static final String JAVAX_INJECT = "javax.inject.Inject";
    public static final String JAKARTA_INJECT = "jakarta.inject.Inject";
    public static final String PROVIDES = "com.google.inject.Provides";
    public static final String BINDING_ANNOTATION = "com.google.inject.BindingAnnotation";
    public static final String JAVAX_QUALIFIER = "javax.inject.Qualifier";
    public static final String JAKARTA_QUALIFIER = "jakarta.inject.Qualifier";
    public static final String PROVIDED_BY = "com.google.inject.ProvidedBy";
    public static final String IMPLEMENTED_BY = "com.google.inject.ImplementedBy";
    public static final String TRANSACTIONAL = "com.google.inject.persist.Transactional";

    public static final String NAMED = "com.google.inject.name.Named";
    public static final String JAVAX_NAMED = "javax.inject.Named";
    public static final String JAKARTA_NAMED = "jakarta.inject.Named";
    public static final String ASSISTED = "com.google.inject.assistedinject.Assisted";
    public static final String ASSISTED_INJECT = "com.google.inject.assistedinject.AssistedInject";

    // Guiced SPI-driven injection point annotations (registered via InjectionPointProvider)
    public static final String ENDPOINT = "com.guicedee.rest.client.annotations.Endpoint";
    public static final String CONFIG_PROPERTY = "org.eclipse.microprofile.config.inject.ConfigProperty";

    // Guiced Vert.x event-bus consumer annotation. Methods (and classes) annotated with it are
    // invoked reflectively by the event bus, so they are framework entry points.
    public static final String VERTX_EVENT_DEFINITION = "com.guicedee.vertx.VertxEventDefinition";

    // Guiced Vert.x event-bus publisher. Injected via @Named("address") VertxEventPublisher<T>.
    public static final String VERTX_EVENT_PUBLISHER = "com.guicedee.vertx.VertxEventPublisher";

    // Scope annotations
    public static final String SCOPE_ANNOTATION = "com.google.inject.ScopeAnnotation";
    public static final Collection<String> SCOPE_META_ANNOTATIONS =
            List.of(SCOPE_ANNOTATION, "javax.inject.Scope", "jakarta.inject.Scope");
    public static final String BIND_SCOPE_PROVIDER = "com.google.inject.gee.BindScopeProvider";
    public static final String SINGLETON = "com.google.inject.Singleton";
    public static final String SESSION_SCOPED = "com.google.inject.servlet.SessionScoped";
    public static final String REQUEST_SCOPED = "com.google.inject.servlet.RequestScoped";
    public static final Collection<String> STANDARD_SCOPES = List.of(SINGLETON, SESSION_SCOPED, REQUEST_SCOPED);
    public static final String REQUEST_PARAMETERS = "com.google.inject.servlet.RequestParameters";

    /**
     * All annotations that mark injection points — includes standard @Inject variants
     * plus Guiced SPI-driven annotations (@Endpoint, @ConfigProperty).
     */
    public static final Collection<String> INJECTS =
            List.of(INJECT, JAVAX_INJECT, JAKARTA_INJECT, ENDPOINT, CONFIG_PROPERTY);

    public static final Collection<String> BINDING_META_ANNOTATIONS =
            List.of(BINDING_ANNOTATION, JAVAX_QUALIFIER, JAKARTA_QUALIFIER);

    public static final Collection<String> NAMED_ANNOTATIONS = List.of(NAMED, JAVAX_NAMED, JAKARTA_NAMED);

    /**
     * Framework entry-point annotations. Methods or classes annotated with these are invoked
     * reflectively by the Guiced runtime (e.g. the Vert.x event bus), so they must not be
     * reported as unused.
     */
    public static final Collection<String> ENTRY_POINTS = List.of(VERTX_EVENT_DEFINITION);
}
