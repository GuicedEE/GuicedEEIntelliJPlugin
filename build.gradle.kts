import org.jetbrains.intellij.platform.gradle.IntelliJPlatformType
import org.jetbrains.intellij.platform.gradle.tasks.VerifyPluginTask
import org.jetbrains.intellij.platform.gradle.tasks.VerifyPluginTask.FailureLevel

plugins {
  id("java")
  id("org.jetbrains.intellij.platform") version "2.5.0"
}

group = "com.guicedee.intellij"
version = "2.8.0-SNAPSHOT"

repositories {
  mavenCentral()
  intellijPlatform {
    defaultRepositories()
  }
}

// Configure Gradle IntelliJ Plugin
// Read more: https://plugins.jetbrains.com/docs/intellij/tools-intellij-platform-gradle-plugin.html
dependencies {
  implementation("org.mozilla:rhino:1.8.1")
  testImplementation("junit:junit:4.13.2")

  intellijPlatform {
    create("IC", "2025.2.6.1")
    pluginVerifier("1.411")
    testFramework(org.jetbrains.intellij.platform.gradle.TestFrameworkType.Platform)
    testFramework(org.jetbrains.intellij.platform.gradle.TestFrameworkType.Plugin.Java)

    // Add necessary plugin dependencies for compilation here
    bundledPlugin("com.intellij.java")
    bundledPlugin("org.jetbrains.plugins.gradle")
    bundledPlugin("org.jetbrains.idea.maven")
    bundledPlugin("com.intellij.properties")
  }
}

intellijPlatform {
  pluginVerification {
    failureLevel = listOf(
      FailureLevel.INVALID_PLUGIN,
      FailureLevel.MISSING_DEPENDENCIES,
      FailureLevel.COMPATIBILITY_PROBLEMS,
      FailureLevel.DEPRECATED_API_USAGES,
      FailureLevel.EXPERIMENTAL_API_USAGES,
      FailureLevel.INTERNAL_API_USAGES,
      FailureLevel.SCHEDULED_FOR_REMOVAL_API_USAGES
    )
    ides {
      val community = IntelliJPlatformType.IntellijIdeaCommunity
      val idea = IntelliJPlatformType.IntellijIdeaUltimate
      // 2025.2 had separate editions. Starting with 2025.3, IDEA ships one distribution.
      val targets = listOf(
        Triple(community, "2025.2", "252-ga"),
        Triple(idea, "2025.2", "252-ultimate"),
        Triple(community, "2025.2.6.6", "252-latest"),
        Triple(idea, "2025.3.6.4", "253"),
        Triple(idea, "2026.1.5.3", "261"),
        Triple(idea, "2026.2.7", "262"),
        Triple(idea, "2026.3.2", "263")
      )
      targets.forEach { (type, version, target) ->
        val localPath = providers.gradleProperty("compatibilityIde.$target").orNull
        if (localPath == null) ide(type, version) else local(file(localPath))
      }
    }
  }
  pluginConfiguration {
    ideaVersion {
      sinceBuild = "252.23892.409"
      untilBuild = provider { null }
    }

    changeNotes = """
      <h3>2.8.0-SNAPSHOT</h3>
      <ul>
        <li>Use Guiced snapshots by default in App Builder and custom projects.</li>
        <li>Generate projects from website stacks and prefer Kotlin templates in Kotlin source roots.</li>
      </ul>
      <h3>2.7.0</h3>
      <ul>
        <li>Document the verified Maven browser fixture, supported Linux browsers and JVM service boundary in the plugin guide.</li>
        <li>Document Guiced 2.7.0 Native image starter generation for Maven and Gradle application modules.</li>
      </ul>
      <h3>2.6.0</h3>
      <ul>
        <li>Generated Maven and Gradle projects import the Guiced and test BOMs under the com.guicedee group.</li>
        <li>Generated projects resolve Guiced artifacts from its public Maven repositories.</li>
        <li>Add HTTP Proxy, gRPC, Cerial and MicroProfile Metrics choices from the App Builder.</li>
        <li>Java/Kotlin project selection, 56 Kotlin file templates, mixed-source JPMS Maven/Gradle builds and generated Kotlin tests.</li>
        <li>Guiced 2.6.0 adds modular Firebase Admin and Commercetools SDKs with shared modular support libraries.</li>
        <li>Select Firebase Admin and Commercetools independently in the project wizard, with matching Maven/Gradle dependencies and JPMS module names.</li>
        <li>Opt-in native-image starter beside jlink: SPI discovery, reflection registration and a modular GraalVM build guide.</li>
      </ul>
      <h3>2.5.0</h3>
      <ul>
        <li>Generated Maven and Gradle projects target Guiced and test BOMs 2.5.0</li>
      </ul>
      <h3>2.4.1</h3>
      <ul>
        <li>IntelliJ IDEA 2026.3 compatibility: replace removed StdModuleTypes with JavaModuleType</li>
        <li>Use public PSI APIs for package lookup and annotation values</li>
        <li>Avoid the scheduled-for-removal Query.iterator API in event-bus publisher navigation</li>
        <li>Use OpenFileDescriptor navigation for newly created providers</li>
        <li>Generated applications use Guiced 2.4.1 with Jackson 3 cloud logging and Hazelcast packaging fixes</li>
      </ul>
      <h3>2.4.0</h3>
      <ul>
        <li>Generated single-module and multi-module Maven and Gradle projects use Guiced and test BOMs 2.4.0</li>
        <li>Java 25 baseline with ClassGraph 6.0.0 managed by the Guiced BOM</li>
        <li>Separate cache-only and clustered Hazelcast options with explicit TCP membership and advertised event-bus endpoints</li>
        <li>Application entry points await asynchronous startup through GuiceApplication.run</li>
        <li>Shared Vert.x options and shutdownSortOrder lifecycle templates</li>
      </ul>
      <h3>2.3.0</h3>
      <ul>
        <li>Explicit Vert.x clustering wizard option with TCP membership, advertised event-bus endpoints and isolated node examples</li>
        <li>Basic and web entry points use GuiceApplication.run with explicit scanning and await asynchronous startup</li>
        <li>Hazelcast cache-only scaffolding and annotation intentions remain unclustered; event-bus options have a dedicated intention</li>
        <li>Vert.x configurator templates compose shared options; destroy hooks use shutdownSortOrder</li>
        <li>Generated Maven and Gradle projects use Guiced and test BOMs 2.3.0, with Vert.x 5.2.1 and Netty 4.2.19.Final managed by the Guiced BOM</li>
        <li>Single-module and multi-module Maven projects use the Java 25 baseline</li>
        <li>Local dependency scope support for injected constructor parameters and fields</li>
        <li>Scope conflict inspections recognise custom scope annotations; lifetime inspections include local request and session scopes</li>
        <li>Scope annotation templates include type, method, parameter, and field targets</li>
        <li>Guice documentation explains consumer-local caching, wrapped binding scopes, and scope SPI registration</li>
      </ul>
      <h3>2.2.0</h3>
      <ul>
        <li>Guiced 2.2.0 baseline — generated projects now reference com.guicedee BOMs 2.2.0 (Vert.x 5.1.5, Jackson 3.2.1, Hibernate ORM 7.4.3)</li>
        <li>GraphQL instrumentation fix — Vert.x future and JSON object adapters now combine through a single ChainedInstrumentation</li>
        <li>GraphQL dependency hygiene — GraphQL-Java's shaded Guava copy stripped and rewired to canonical com.google.common (clean JPMS graph, tracks Guava CVE fixes)</li>
        <li>Telemetry — module now supports 3 new endpoints, with its underlying dependency upgraded to the latest version</li>
        <li>Hibernate ORM 7.4.3 + Hibernate Reactive 4.5.1 — version-locked pair; hibernate-maven-plugin and hibernate-processor pinned to the same ORM build</li>
        <li>Security updates — pgJDBC 42.7.13, SCRAM 3.4, Jackson 3.2.1 and Spring 6.2.19 close four advisories; Bouncy Castle 1.85</li>
        <li>Deterministic BOM resolution — Guiced BOMs no longer emit Maven 4 "Ignored POM import" model problems</li>
      </ul>
      <h3>2.1.0</h3>
      <ul>
        <li>Cloud support — Service Registry, Consul, Consul Service Resolver, and Azure Container Apps wizard options</li>
        <li>Cloud intention actions — quick-add @ServiceRegistryOptions, @RegisteredService, and @AzureContainerApps annotations to package-info</li>
        <li>IBM MQ intention action — quick-add @IBMMQConnectionOptions annotation</li>
        <li>Verticle intention action — quick-add verticle scaffolding</li>
        <li>Queue Publisher intention action — inject QueuePublisher fields</li>
        <li>Annotation dialog — unified "Add Annotation" dialog for all package-info annotations</li>
        <li>IntelliJ Platform 2025.2.6.1 baseline (sinceBuild 252)</li>
        <li>Platform Gradle Plugin updated to 2.5.0</li>
      </ul>
      <h3>2.0.1</h3>
      <ul>
        <li>Added Gradle project generation support (Gradle 9.0+ with JDK 25 toolchain)</li>
        <li>Build tool selection (Maven / Gradle) in project wizard</li>
        <li>Kafka Consumer file template and wizard integration</li>
        <li>IBM MQ Consumer file template and wizard integration</li>
        <li>Cassandra Module file template for Vert.x Cassandra client</li>
        <li>MongoDB Module file template for Vert.x Mongo client</li>
        <li>Redis Module file template for Vert.x Redis integration</li>
        <li>HTTP Proxy Module file template for Vert.x HttpProxy reverse proxy</li>
        <li>Persistence template updated to use ConnectionBaseInfoFactory</li>
        <li>Updated Guiced brand colour in SVG icons</li>
        <li>Removed deprecated Query.forEach(Consumer) usage</li>
      </ul>
      <h3>2.0.0</h3>
      <ul>
        <li>Merged JetBrains Guice plugin with Guiced framework support</li>
        <li>Full JIT (just-in-time) binding support — click-through navigation for concrete class injection</li>
        <li>Bidirectional gutter navigation between injection points and bound classes</li>
        <li>@Inject fields correctly marked as implicitly used, read, and written</li>
        <li>REST Service creation with optional service class and DB session support</li>
        <li>REST Client template with @Endpoint support</li>
        <li>Mail Client template for Guiced mail module</li>
        <li>MicroProfile Health Check template</li>
        <li>Authentication and Authorization Provider templates</li>
        <li>Hazelcast caching support in project wizard</li>
        <li>MicroProfile Config, Health, Metrics, Telemetry, and OpenAPI wizard options</li>
        <li>REST Client checkbox in Web Reactive wizard options</li>
        <li>Guiced guice-core documentation and SPI extension points</li>
        <li>Support for @ImplementedBy and @ProvidedBy navigation</li>
      </ul>
    """.trimIndent()
  }
}

tasks {
  named<VerifyPluginTask>("verifyPlugin") {
    // All Guiced plugin dependencies ship with IDEA. Check the installed IDE without
    // falling back to Marketplace plugins from a different build.
    offline = true
  }
  // Set the JVM compatibility versions
  withType<JavaCompile> {
    sourceCompatibility = "21"
    targetCompatibility = "21"
  }
}
