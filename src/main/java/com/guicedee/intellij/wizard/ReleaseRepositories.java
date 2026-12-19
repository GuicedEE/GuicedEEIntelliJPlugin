// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

final class ReleaseRepositories {
    private static final String GUICED_RELEASES_URL = "https://maven.guiced.net/releases/";
    private static final String GUICED_SNAPSHOTS_URL = "https://maven.guiced.net/snapshots/";

    static final String MAVEN = """
                <repositories>
                    <repository>
                        <id>central</id>
                        <url>https://repo.maven.apache.org/maven2</url>
                    </repository>
                    <repository>
                        <id>guicednet-releases</id>
                        <url>%s</url>
                        <snapshots><enabled>false</enabled></snapshots>
                    </repository>
                    <repository>
                        <id>guicednet-snapshots</id>
                        <url>%s</url>
                        <releases><enabled>false</enabled></releases>
                        <snapshots><enabled>true</enabled></snapshots>
                    </repository>
                </repositories>
            """.formatted(GUICED_RELEASES_URL, GUICED_SNAPSHOTS_URL);

    static final String GRADLE = """
            mavenCentral()
            maven {
                url = uri("%s")
                mavenContent { releasesOnly() }
                content { includeGroupByRegex("com[.]guicedee([.].*)?") }
            }
            maven {
                url = uri("%s")
                mavenContent { snapshotsOnly() }
                content { includeGroupByRegex("com[.]guicedee([.].*)?") }
            }
            """.formatted(GUICED_RELEASES_URL, GUICED_SNAPSHOTS_URL);

    private ReleaseRepositories() {}
}
