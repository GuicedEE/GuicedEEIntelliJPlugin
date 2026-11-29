package com.guicedee.intellij.wizard;

final class ReleaseRepositories {
    private static final String GITHUB_PACKAGES_URL = "https://maven.pkg.github.com/guicedee/packages";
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
                    <!-- To read GuicedEE snapshots from GitHub Packages, configure server "github" with a read:packages token. -->
                    <repository>
                        <id>github</id>
                        <url>%s</url>
                        <releases><enabled>true</enabled></releases>
                        <snapshots><enabled>true</enabled></snapshots>
                    </repository>
                </repositories>
            """.formatted(GUICED_RELEASES_URL, GUICED_SNAPSHOTS_URL, GITHUB_PACKAGES_URL);

    static final String GRADLE = """
            mavenCentral()
            maven {
                url = uri("%s")
                mavenContent { releasesOnly() }
                content { includeGroupByRegex("guiced[.]net([.].*)?") }
            }
            maven {
                url = uri("%s")
                mavenContent { snapshotsOnly() }
                content { includeGroupByRegex("guiced[.]net([.].*)?") }
            }
            // For GitHub Packages, supply a username and a classic token with read:packages.
            val githubUser = providers.gradleProperty("gpr.user").orElse(providers.environmentVariable("GITHUB_ACTOR"))
            val githubToken = providers.gradleProperty("gpr.key").orElse(providers.environmentVariable("GITHUB_TOKEN"))
            if (githubUser.isPresent && githubToken.isPresent) {
                maven {
                    name = "GitHubPackages"
                    url = uri("%s")
                    credentials {
                        username = githubUser.get()
                        password = githubToken.get()
                    }
                    content {
                        includeGroupByRegex("guiced[.]net([.].*)?")
                        includeGroup("com.guicedee.persistence")
                    }
                }
            }
            """.formatted(GUICED_RELEASES_URL, GUICED_SNAPSHOTS_URL, GITHUB_PACKAGES_URL);

    private ReleaseRepositories() {
    }
}
