# Guiced — IntelliJ IDEA Plugin

Full **Google Guice** and **Guiced 2.8.0-SNAPSHOT** framework support for IntelliJ IDEA 2025.2 through 2026.3.

## Create a project

In **New Project → Guiced Application**, use **App Builder** for the website presets or **Custom / multi-module** for the original wizard. Set the Maven coordinates and base package. Choose Java or Kotlin, Maven or Gradle, and JVM, jlink or native packaging. The artifact ID becomes the JPMS name with hyphens replaced by dots.

**Guiced snapshots** is selected by default. Clear it in App Builder to generate a 2.7.0 release project. Custom projects use the snapshot BOMs.

Search the 18 stacks by name or included module, then combine the ones you need. **Modules** lets you adjust the resulting selection and shows how many modules the wizard will use. Enable module starters to include source examples. AI examples, APM skills and the WebAssembly skill are optional. Selecting Azure Container Apps, GCP Cloud Run, AWS ECS, Firebase Hosting or Kubernetes adds deployment files. Review the generated workflow before publishing the project.

Use **Preview files** to inspect the output, **Export ZIP** to save an archive or finish the wizard to write the files directly. Choose an empty destination to avoid file conflicts. Generation works offline. Building the project requires JDK 25 and access to the selected dependencies.

For a new component, select its package under `src/main/java` or `src/main/kotlin` and use **New → Guiced**. Kotlin source folders offer Kotlin first when a Kotlin template is available. For a package annotation, select a Java package without an existing `package-info.java`. Review dependency changes before reloading Maven or Gradle, especially in projects with custom dependency conventions.

## Maintain the App Builder

The checked-in generator and catalog come from the generated website TypeScript. To refresh them, generate the sibling Website application and install its TypeScript dependencies, then run `node scripts/sync-builder.cjs` here. The script selects the file-generation methods and replaces the browser ZIP writer with an in-memory file map. Rhino runs the bundled code in the IDE. The sync script also aligns REST client and RabbitMQ publisher imports with Guice's binding annotations.

Run `./gradlew test buildPlugin` with JDK 21. To compile the full template fixtures with JDK 25 and Maven 4, run the following commands.

```sh
python scripts/verify-java-templates.py
mvn -f build/java-template-fixture/pom.xml verify
python scripts/verify-kotlin-templates.py
mvn -f build/kotlin-template-fixture/pom.xml verify
```

## Features

### Guiced Framework Support

- **Project creation** — scaffold Java or Kotlin projects targeting JDK 25 with Maven or Gradle BOMs at 2.8.0-SNAPSHOT and `module-info.java`.
- **App Builder modules** — select HTTP Proxy, gRPC, Cerial serial-port integration, and MicroProfile Metrics in the wizard.
- **Cloud SDKs** — independently select Firebase Admin (Auth, Messaging, Firestore) and Commercetools (commerce API and GraphQL client). Maven and Gradle use the BOM-managed `com.guicedee.services` wrappers and preserve `firebase.admin` and `commercetools.sdk.java.api` in JPMS descriptors.
- **Native image starter** — select **Native image starter (SPI)** for a Guiced 2.8.0-SNAPSHOT Maven or Gradle project. The wizard clears the jlink choice and generates an SPI bootstrap, JPMS and service-file registrations, a modular argument-file helper, and a `NATIVE.md` guide in the application module. Use GraalVM for JDK 25 and add the reachability metadata required by your workload. [Verified Guiced native examples and launchers](https://github.com/GuicedEE/DevelopmentSuite/blob/d7025e45601470705507d9ff9c6e93ea861c210a/docs/native-image/verification/cross-product.json)
- **Application startup** — basic and web entry points use `GuiceApplication.run(Runnable)`, register their JPMS module and enable scanning before injection. The runner awaits asynchronous startup and cleans up failed startup before an unsuccessful process exit.
- **Java 25 compilation** — generated Maven module POMs pin Compiler Plugin 3.15.0; JPMS descriptors require `com.guicedee.guicedinjection` for the application runner.
- **Explicit clustering** — separate Hazelcast cache-only and Vert.x cluster choices; generate TCP membership, advertised event-bus endpoints and local node examples
- **File templates** for common Guiced components:
  - Guice Modules
  - Lifecycle Hooks (Pre-Startup, Post-Startup, Pre-Destroy)
  - REST Services (with optional service class and DB session)
  - REST Clients with `@Endpoint`
  - Router Configurations
  - Persistence / Database Modules
  - Cassandra Modules
  - WebSocket Channels, Message Receivers, and Hooks
  - RabbitMQ Consumers
  - Kafka Consumers
  - Vert.x Startup and Configurators
  - Authentication Providers (`IGuicedAuthenticationProvider`)
  - Authorization Providers (`IGuicedAuthorizationProvider`)
  - Classpath Scanner SPIs
- **Intention actions** for annotation-driven configuration:
  - `@RabbitConnectionOptions` / `@QueueExchange` / `@QueuePublisher`
  - `@AuthOptions`, `@OAuth2Options`, `@JwtAuthOptions`, `@AbacOptions`
  - `@OtpAuthOptions`, `@PropertyFileAuthOptions`, `@LdapAuthOptions`
  - `@HtpasswdAuthOptions`, `@HtdigestAuthOptions`
    - `@KafkaConnectionOptions`
    - `@Verticle` and `package-info.java` annotations
- **Entry-point recognition** — methods (and classes) annotated with `@VertxEventDefinition` are treated as framework entry points, so event-bus consumers invoked reflectively by the runtime are never reported as unused
- **Run configurations** — detect and run Guiced applications directly from the gutter

### Clustering and WebSocket continuity

Selecting Hazelcast creates an owned embedded cache member with `clustered=false` and `joinType=NONE`.
Selecting **Vert.x clustering (Hazelcast)** adds intentional TCP configuration in a dedicated `cluster/package-info.java`,
along with `cluster-a.env.example`, `cluster-b.env.example`, `single-instance.env.example`, and `CLUSTERING.md`.
Maven and Gradle use `com.guicedee:hazelcast` and JPMS requires `com.guicedee.guicedhazelcast`.
Example environment files must be loaded into separate processes explicitly; they are not automatically read.
The single-instance example disables both cluster and client activation. Configure only one server annotation per assembled application.

The Hazelcast server annotation intention starts with cache-only defaults. The annotation picker and dedicated
`@EventBusOptions` intention also support transport configuration. `VertxConfigurator` templates customize shared
`VertxOptions` before builder hooks, and destroy-hook templates use `shutdownSortOrder()`.
Server configuration SPIs are intentional configuration; do not create extra members or replace the built-in cluster manager.

Public broadcasts retain cluster fan-out; socket commands and private replies/storage remain owner-local.
Protected destinations require verified identity and atomic single-use session-bound capability handling.
On reconnect, acquire fresh capabilities, restore subscriptions and fetch authoritative state. Raw/STOMP sockets
bound slow peers and release consumers, groups and connection state. See the website's
[continuity guide](https://guicedee.com/capabilities#clustering-websocket-continuity) and
[activation reference](https://guicedee.com/environment-variables#hazelcast-clustering).

### Google Guice Support

- **Binding navigation** — click-through between injection points and `bind()` statements
- **JIT binding support** — gutter navigation for concrete-class injection without explicit bindings
- **`@ImplementedBy` / `@ProvidedBy` navigation**
- **SPI injection point recognition** — `@Endpoint` (REST Client) and `@ConfigProperty` (MicroProfile Config) fields treated as injection points with implicit usage detection
- **`@Inject` fields** correctly marked as implicitly used, read, and written
- **18 inspections** for common Guice mistakes (conflicting annotations, uninstantiable bindings, redundant bindings, scope issues, etc.)
- **Intention actions** to move bindings and scopes to class annotations
- **File templates** for Guice modules, providers, binding annotations, scope annotations, and method interceptors

### Guiced guice-core

The plugin documents the **Guiced guice-core** module — an enhanced, JPMS-ready fork of Google Guice:

- Full `module-info.java` (`module com.google.guice`) with explicit exports, requires, and uses
- JDK 25+ compatibility without `--add-opens` hacks
- Jakarta namespace (`jakarta.inject`, `jakarta.annotation`)
- Six `ServiceLoader`-based SPI extension points (`com.google.inject.gee`):

| SPI | Purpose |
|-----|---------|
| `InjectionPointProvider` | Register custom annotations that mark injection points |
| `InjectorAnnotationsProvider` | Declare additional injector annotations |
| `BindScopeProvider` | Programmatically bind custom scope annotations |
| `ScopeAnnotationProvider` | Supply scope meta-annotations that identify concrete scope annotations |
| `BindingAnnotationProvider` | Supply custom binding annotations |
| `NamedAnnotationProvider` | Map custom naming annotations to `@Named` |

- Multibindings built-in (`MapBinder`, `Multibinder`, `OptionalBinder`)
- Drop-in replacement — all public Guice APIs unchanged

### Local dependency scopes

Guiced supports scope annotations on injected constructor parameters and fields:

```java
@Inject Handler(@RequestScoped RequestState state) { ... }
@Inject @RequestScoped RequestState fieldState;
```

Providers are shared within the consuming constructor or field group by scope annotation and
dependency key. Different consumers and different scope annotations remain isolated. The local
scope wraps any existing binding scope; direct injection retains the original binding. Method
injection and provider-method parameters retain their existing behavior.

The scope annotation template includes `TYPE`, `METHOD`, `PARAMETER`, and `FIELD` targets.
Declare runtime retention and `@ScopeAnnotation`, then bind the concrete annotation with
`Binder.bindScope()` or a `BindScopeProvider`. Register providers through JPMS `provides`, or
`META-INF/services` on the classpath. If using a different scope meta-annotation, return its
marker type from `ScopeAnnotationProvider`; the concrete annotation still needs a binding.
Unregistered scopes fail injector creation. Applications own request boundaries and asynchronous
context propagation.

The plugin detects conflicting standard and custom scopes marked with `@ScopeAnnotation`,
`javax.inject.Scope`, or `jakarta.inject.Scope`. In Guiced projects, the existing lifetime
inspections also check local request/session scopes on injected fields and constructor parameters.

## Browser WebAssembly on Guiced 2.7.0

The wizard generates JVM applications with Maven or Gradle and offers jlink and native-image packaging. For the core GuicedEE WebAssembly browser workflow, open the [WebAssembly repository](https://github.com/GuicedEE/WebAssembly) as a Maven project using JDK 25 and Node 24.22.1. From its root run `./browser/build.sh`, then run `npm ci`, `npx playwright install chromium firefox` and `npm test` in `browser/`. Chrome for Testing 159.0.8154.6 and Firefox 159.0 load the Wasm GC module on Linux. The JVM owns inbound servers and database operations. [Browser example and supported components](https://github.com/GuicedEE/WebAssembly/blob/7358a2e2644aca284162d7d89b14cf6ad49c8cf0/browser/README.md)

## Resolving Guiced 2.8.0-SNAPSHOT

Generated Maven and Gradle projects import `com.guicedee:bom:2.8.0-SNAPSHOT` and configure the [public release repository](https://maven.guiced.net/releases/) and [snapshot repository](https://maven.guiced.net/snapshots/). For an unpublished build, use the Maven repository where you installed the Guiced artifacts.

## Compatibility verification

Generated modules inherit the project SDK unless a module SDK is selected. On IntelliJ IDEA 2025.2, the Maven 4 rc-7 wrapper can fail during IDE import with a closed terminal. For new wrapper projects on that IDE branch, the wizard switches the project importer from the wrapper to bundled Maven 3. The Maven 4 command-line wrapper remains available. Kotlin projects on 2025.2 delegate builds to Maven because its Kotlin JPS compiler cannot compile Kotlin 2.4.21. The older editor may still report unsupported Kotlin metadata. Use IDEA 2026.3.2 for Kotlin 2.4.21 editor support.

Run the wizard tests and JetBrains Plugin Verifier on the packaged plugin with JDK 21.

```powershell
$env:JAVA_HOME = 'C:/Software/jdk/21'
./gradlew.bat test verifyPluginStructure verifyPluginProjectConfiguration verifyPlugin --console=plain
```

The descriptor sets the minimum build to 252.23892.409. The releases below define the tested range. Later IDE branches need their own verification.

| Target | Versions checked |
| --- | --- |
| 2025.2 | 2025.2 Community and Ultimate, plus 2025.2.6.6 Community |
| 2025.3 | 2025.3.6.4 |
| 2026.1 | 2026.1.5.3 |
| 2026.2 | 2026.2.7 |
| 2026.3 | 2026.3.2 |

The build fails for invalid plugins, missing dependencies, binary compatibility problems, and calls to deprecated, experimental, internal, or scheduled-for-removal APIs. Reports are in `build/reports/pluginVerifier`. The ZIP is at `build/distributions/GEEIntelliJPlugin-2.8.0-SNAPSHOT.zip`.

Gradle downloads the pinned IDEs by default. The verifier resolves plugin dependencies from each IDE installation because Guiced only requires bundled plugins. To reuse an extracted copy of a target build, pass its IDE installation directory, for example `-PcompatibilityIde.263=C:/IDE/idea-2026.3.2`.

## Requirements

- IntelliJ IDEA 2025.2 (build 252.23892.409) or later. Verification covers branches through 2026.3.
- Java, Maven, Gradle, and Properties plugins (bundled)

## License

See [LICENSE](LICENSE).

## Kotlin project and file templates

Choose **Kotlin** beside Maven/Gradle in the project wizard. Single-module and multi-module projects include
Kotlin 2.4.21, `com.guicedee:kotlin:2.8.0-SNAPSHOT`, Kotlin source/test roots, compiler configuration, and JUnit tests.
The New Guiced File dialog offers Kotlin variants for all 56 class/interface/annotation templates.
The nine package-annotation templates remain Java `package-info.java` files; JPMS descriptors and native
registration/build helpers also remain Java. Kotlin and Java compile into the same named application module.
Classes and service methods are open where Guice interception may be used.

Generated Gradle tests assemble Java descriptors and Kotlin classes into a test module JAR before execution.
Maven tests use separate application/test module descriptors. Keep Kotlin sources under `src/main/kotlin`,
tests under `src/test/kotlin`, and descriptors under the corresponding Java roots.
For suspending work, inject `GuicedCoroutines` and return `coroutines.future { ... }` from ordinary REST methods.

Validation commands and coverage: [Kotlin generator validation](docs/kotlin-generation.md).
