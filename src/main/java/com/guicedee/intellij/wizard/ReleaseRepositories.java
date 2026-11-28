package com.guicedee.intellij.wizard;

final class ReleaseRepositories {
    private static final String GITHUB_PACKAGES_URL = "https://maven.pkg.github.com/guicedee/packages";

    static final String MAVEN = """
                <repositories>
                    <repository>
                        <id>central</id>
                        <url>https://repo.maven.apache.org/maven2</url>
                    </repository>
                    <!-- While 2.6.0 is on GitHub Packages, set server "github" in ~/.m2/settings.xml with a read:packages token. -->
                    <repository>
                        <id>github</id>
                        <url>%s</url>
                        <releases><enabled>true</enabled></releases>
                        <snapshots><enabled>false</enabled></snapshots>
                    </repository>
                </repositories>
            """.formatted(GITHUB_PACKAGES_URL);

    static final String GRADLE = """
            mavenCentral()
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
                    mavenContent { releasesOnly() }
                    content { includeGroupByRegex("com[.]guicedee([.].*)?") }
                }
            }
            """.formatted(GITHUB_PACKAGES_URL);

    private ReleaseRepositories() {
    }
}
