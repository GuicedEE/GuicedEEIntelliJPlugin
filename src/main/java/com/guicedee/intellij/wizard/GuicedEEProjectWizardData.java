// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.wizard;

import java.util.ArrayList;
import java.util.List;

/**
 * Data class to store Guiced project wizard settings.
 */
public class GuicedEEProjectWizardData {
    AppBuilder.Options builderOptions;

    /**
     * Data class to store module-specific settings.
     */
    public static class ModuleData {
        private boolean firebaseAdmin;
        private boolean commercetools;

        public boolean isFirebaseAdmin() {
            return firebaseAdmin;
        }

        public void setFirebaseAdmin(boolean value) {
            firebaseAdmin = value;
        }

        public boolean isCommercetools() {
            return commercetools;
        }

        public void setCommercetools(boolean value) {
            commercetools = value;
        }

        private String name;
        private String artifactId;

        // Main feature groups
        private boolean webReactive;
        private boolean database;
        private boolean messaging;
        private boolean microProfile;
        private boolean tests;

        // Tests sub-options
        private boolean testsTestContainers;

        // Web Reactive sub-options
        private boolean webReactiveRest;
        private boolean webReactiveRestClient;
        private boolean webReactiveWebSockets;
        private boolean webReactiveSwagger;
        private boolean webReactiveWebServices;
        private boolean webReactiveHttpProxy;
        private boolean webReactiveGrpc;
        private boolean cerial;

        // Database sub-options
        private boolean databasePersistence;
        private boolean databasePostgreSQL;
        private boolean databaseMySQL;
        private boolean databaseOracle;
        private boolean databaseDB2;
        private boolean databaseSqlServer;
        private boolean databaseJDBC;
        private boolean databaseMongoDB;
        private boolean databaseCassandra;
        private boolean databaseRedis;

        // Messaging sub-options
        private boolean messagingRabbitMQ;
        private boolean messagingKafka;
        private boolean messagingIBMMQ;

        // Caching
        private boolean caching;

        // Caching sub-options
        private boolean cachingHazelcast;
        private boolean vertxClustering;
        private boolean cachingEhCache;

        // Mail
        private boolean mailClient;

        // Auth sub-options
        private boolean authProvider;
        private boolean authOAuth2;
        private boolean authJwt;
        private boolean authAbac;
        private boolean authOtp;
        private boolean authPropertyFile;
        private boolean authLdap;
        private boolean authHtpasswd;
        private boolean authHtdigest;

        // MicroProfile sub-options
        private boolean microProfileHealth;
        private boolean microProfileConfig;
        private boolean microProfileMetrics;
        private boolean microProfileTelemetry;
        private boolean microProfileOpenAPI;
        private boolean microProfileJwt;

        // Cloud sub-options
        private boolean cloud;
        private boolean cloudServiceDiscovery;
        private boolean cloudRuntimeAutoconfigure;
        private boolean cloudServiceRegistry;
        private boolean cloudConsul;
        private boolean cloudConsulServiceResolver;
        private boolean cloudFaultTolerance;
        private boolean cloudGraphQL;
        private boolean cloudMCP;

        public ModuleData(String name, String artifactId) {
            this.name = name;
            this.artifactId = artifactId;

            // Initialize all features to false
            this.webReactive = false;
            this.database = false;
            this.messaging = false;
            this.microProfile = false;

            // Initialize all sub-options to false
            this.webReactiveRest = false;
            this.webReactiveRestClient = false;
            this.webReactiveWebSockets = false;
            this.webReactiveSwagger = false;
            this.webReactiveWebServices = false;
            this.webReactiveHttpProxy = false;

            this.databasePersistence = false;
            this.databasePostgreSQL = false;
            this.databaseMySQL = false;
            this.databaseOracle = false;
            this.databaseDB2 = false;
            this.databaseSqlServer = false;
            this.databaseJDBC = false;
            this.databaseMongoDB = false;
            this.databaseCassandra = false;
            this.databaseRedis = false;

            this.messagingRabbitMQ = false;
            this.messagingKafka = false;
            this.messagingIBMMQ = false;

            this.caching = false;
            this.cachingHazelcast = false;
            this.cachingEhCache = false;

            this.mailClient = false;
            this.authProvider = false;
            this.authOAuth2 = false;
            this.authJwt = false;
            this.authAbac = false;
            this.authOtp = false;
            this.authPropertyFile = false;
            this.authLdap = false;
            this.authHtpasswd = false;
            this.authHtdigest = false;

            this.microProfileHealth = false;
            this.microProfileConfig = false;
            this.microProfileMetrics = false;
            this.microProfileTelemetry = false;
            this.microProfileOpenAPI = false;
            this.microProfileJwt = false;

            this.tests = false;
            this.testsTestContainers = false;

            this.cloud = false;
            this.cloudServiceDiscovery = false;
            this.cloudRuntimeAutoconfigure = false;
            this.cloudServiceRegistry = false;
            this.cloudConsul = false;
            this.cloudConsulServiceResolver = false;
            this.cloudFaultTolerance = false;
            this.cloudGraphQL = false;
            this.cloudMCP = false;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getArtifactId() {
            return artifactId;
        }

        public void setArtifactId(String artifactId) {
            this.artifactId = artifactId;
        }

        // For backward compatibility
        public boolean isWebApplication() {
            return webReactive;
        }

        public void setWebApplication(boolean webApplication) {
            this.webReactive = webApplication;
        }

        public boolean isDatabaseApplication() {
            return database;
        }

        public void setDatabaseApplication(boolean databaseApplication) {
            this.database = databaseApplication;
        }

        public boolean isRabbitMQSupport() {
            return messagingRabbitMQ;
        }

        public void setRabbitMQSupport(boolean rabbitMQSupport) {
            this.messagingRabbitMQ = rabbitMQSupport;
            if (rabbitMQSupport) {
                this.messaging = true;
            }
        }

        // New getters and setters for main feature groups
        public boolean isWebReactive() {
            return webReactive;
        }

        public void setWebReactive(boolean webReactive) {
            this.webReactive = webReactive;
        }

        public boolean isDatabase() {
            return database;
        }

        public void setDatabase(boolean database) {
            this.database = database;
            if (database) {
                this.databasePersistence = true;
            }
        }

        public boolean isMessaging() {
            return messaging;
        }

        public void setMessaging(boolean messaging) {
            this.messaging = messaging;
        }

        public boolean isMicroProfile() {
            return microProfile;
        }

        public void setMicroProfile(boolean microProfile) {
            this.microProfile = microProfile;
        }

        // Getters and setters for Web Reactive sub-options
        public boolean isWebReactiveRest() {
            return webReactiveRest;
        }

        public void setWebReactiveRest(boolean webReactiveRest) {
            this.webReactiveRest = webReactiveRest;
            if (webReactiveRest) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveRestClient() {
            return webReactiveRestClient;
        }

        public void setWebReactiveRestClient(boolean webReactiveRestClient) {
            this.webReactiveRestClient = webReactiveRestClient;
            if (webReactiveRestClient) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveWebSockets() {
            return webReactiveWebSockets;
        }

        public void setWebReactiveWebSockets(boolean webReactiveWebSockets) {
            this.webReactiveWebSockets = webReactiveWebSockets;
            if (webReactiveWebSockets) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveSwagger() {
            return webReactiveSwagger;
        }

        public void setWebReactiveSwagger(boolean webReactiveSwagger) {
            this.webReactiveSwagger = webReactiveSwagger;
            if (webReactiveSwagger) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveWebServices() {
            return webReactiveWebServices;
        }

        public void setWebReactiveWebServices(boolean webReactiveWebServices) {
            this.webReactiveWebServices = webReactiveWebServices;
            if (webReactiveWebServices) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveHttpProxy() {
            return webReactiveHttpProxy;
        }

        public void setWebReactiveHttpProxy(boolean webReactiveHttpProxy) {
            this.webReactiveHttpProxy = webReactiveHttpProxy;
            if (webReactiveHttpProxy) {
                this.webReactive = true;
            }
        }

        public boolean isWebReactiveGrpc() {
            return webReactiveGrpc;
        }

        public void setWebReactiveGrpc(boolean webReactiveGrpc) {
            this.webReactiveGrpc = webReactiveGrpc;
            if (webReactiveGrpc) {
                this.webReactive = true;
            }
        }

        public boolean isCerial() {
            return cerial;
        }

        public void setCerial(boolean cerial) {
            this.cerial = cerial;
        }

        // Getters and setters for Database sub-options
        public boolean isDatabasePersistence() {
            return databasePersistence;
        }

        public void setDatabasePersistence(boolean databasePersistence) {
            this.databasePersistence = databasePersistence;
            if (databasePersistence) {
                this.database = true;
            }
        }

        public boolean isDatabasePostgreSQL() {
            return databasePostgreSQL;
        }

        public void setDatabasePostgreSQL(boolean databasePostgreSQL) {
            this.databasePostgreSQL = databasePostgreSQL;
            if (databasePostgreSQL) {
                this.database = true;
                if (this.databaseJDBC) {
                    this.databaseJDBC = false;
                }
            }
        }

        public boolean isDatabaseMySQL() {
            return databaseMySQL;
        }

        public void setDatabaseMySQL(boolean databaseMySQL) {
            this.databaseMySQL = databaseMySQL;
            if (databaseMySQL) {
                this.database = true;
                if (this.databaseJDBC) {
                    this.databaseJDBC = false;
                }
            }
        }

        public boolean isDatabaseOracle() {
            return databaseOracle;
        }

        public void setDatabaseOracle(boolean databaseOracle) {
            this.databaseOracle = databaseOracle;
            if (databaseOracle) {
                this.database = true;
                if (this.databaseJDBC) {
                    this.databaseJDBC = false;
                }
            }
        }

        public boolean isDatabaseDB2() {
            return databaseDB2;
        }

        public void setDatabaseDB2(boolean databaseDB2) {
            this.databaseDB2 = databaseDB2;
            if (databaseDB2) {
                this.database = true;
                if (this.databaseJDBC) {
                    this.databaseJDBC = false;
                }
            }
        }

        public boolean isDatabaseSqlServer() {
            return databaseSqlServer;
        }

        public void setDatabaseSqlServer(boolean databaseSqlServer) {
            this.databaseSqlServer = databaseSqlServer;
            if (databaseSqlServer) {
                this.database = true;
                if (this.databaseJDBC) {
                    this.databaseJDBC = false;
                }
            }
        }

        public boolean isDatabaseJDBC() {
            return databaseJDBC;
        }

        public void setDatabaseJDBC(boolean databaseJDBC) {
            this.databaseJDBC = databaseJDBC;
            if (databaseJDBC) {
                this.database = true;
                // If JDBC is selected, deselect all other database options
                this.databasePostgreSQL = false;
                this.databaseMySQL = false;
                this.databaseOracle = false;
                this.databaseDB2 = false;
                this.databaseSqlServer = false;
            }
        }

        // Getters and setters for Messaging sub-options
        public boolean isMessagingRabbitMQ() {
            return messagingRabbitMQ;
        }

        public void setMessagingRabbitMQ(boolean messagingRabbitMQ) {
            this.messagingRabbitMQ = messagingRabbitMQ;
            if (messagingRabbitMQ) {
                this.messaging = true;
            }
        }

        // Getters and setters for MicroProfile sub-options
        public boolean isMicroProfileHealth() {
            return microProfileHealth;
        }

        public void setMicroProfileHealth(boolean microProfileHealth) {
            this.microProfileHealth = microProfileHealth;
            if (microProfileHealth) {
                this.microProfile = true;
            }
        }

        public boolean isMicroProfileConfig() {
            return microProfileConfig;
        }

        public void setMicroProfileConfig(boolean microProfileConfig) {
            this.microProfileConfig = microProfileConfig;
            if (microProfileConfig) {
                this.microProfile = true;
            }
        }

        public boolean isMicroProfileMetrics() {
            return microProfileMetrics;
        }

        public void setMicroProfileMetrics(boolean microProfileMetrics) {
            this.microProfileMetrics = microProfileMetrics;
            if (microProfileMetrics) {
                this.microProfile = true;
            }
        }

        public boolean isMicroProfileTelemetry() {
            return microProfileTelemetry;
        }

        public void setMicroProfileTelemetry(boolean microProfileTelemetry) {
            this.microProfileTelemetry = microProfileTelemetry;
            if (microProfileTelemetry) {
                this.microProfile = true;
            }
        }

        public boolean isMicroProfileOpenAPI() {
            return microProfileOpenAPI;
        }

        public void setMicroProfileOpenAPI(boolean microProfileOpenAPI) {
            this.microProfileOpenAPI = microProfileOpenAPI;
            if (microProfileOpenAPI) {
                this.microProfile = true;
            }
        }

        public boolean isMicroProfileJwt() {
            return microProfileJwt;
        }

        public void setMicroProfileJwt(boolean microProfileJwt) {
            this.microProfileJwt = microProfileJwt;
            if (microProfileJwt) {
                this.microProfile = true;
            }
        }

        public boolean isTests() {
            return tests;
        }

        public void setTests(boolean tests) {
            this.tests = tests;
        }

        public boolean isTestsTestContainers() {
            return testsTestContainers;
        }

        public void setTestsTestContainers(boolean testsTestContainers) {
            this.testsTestContainers = testsTestContainers;
            if (testsTestContainers) {
                this.tests = true;
            }
        }

        public boolean isMessagingKafka() {
            return messagingKafka;
        }

        public void setMessagingKafka(boolean v) {
            this.messagingKafka = v;
            if (v) this.messaging = true;
        }

        public boolean isMessagingIBMMQ() {
            return messagingIBMMQ;
        }

        public void setMessagingIBMMQ(boolean v) {
            this.messagingIBMMQ = v;
            if (v) this.messaging = true;
        }

        public boolean isCaching() {
            return caching;
        }

        public void setCaching(boolean caching) {
            this.caching = caching;
        }

        public boolean isCachingHazelcast() {
            return cachingHazelcast;
        }

        public void setCachingHazelcast(boolean v) {
            this.cachingHazelcast = v;
            if (v) this.caching = true;
            else this.vertxClustering = false;
        }

        public boolean isVertxClustering() {
            return vertxClustering;
        }

        public void setVertxClustering(boolean enabled) {
            this.vertxClustering = enabled;
            if (enabled) setCachingHazelcast(true);
        }

        public boolean isCachingEhCache() {
            return cachingEhCache;
        }

        public void setCachingEhCache(boolean v) {
            this.cachingEhCache = v;
            if (v) this.caching = true;
        }

        public boolean isMailClient() {
            return mailClient;
        }

        public void setMailClient(boolean v) {
            this.mailClient = v;
        }

        public boolean isAuthProvider() {
            return authProvider;
        }

        public void setAuthProvider(boolean v) {
            this.authProvider = v;
        }

        // Auth sub-options
        public boolean isAuthOAuth2() {
            return authOAuth2;
        }

        public void setAuthOAuth2(boolean v) {
            this.authOAuth2 = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthJwt() {
            return authJwt;
        }

        public void setAuthJwt(boolean v) {
            this.authJwt = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthAbac() {
            return authAbac;
        }

        public void setAuthAbac(boolean v) {
            this.authAbac = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthOtp() {
            return authOtp;
        }

        public void setAuthOtp(boolean v) {
            this.authOtp = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthPropertyFile() {
            return authPropertyFile;
        }

        public void setAuthPropertyFile(boolean v) {
            this.authPropertyFile = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthLdap() {
            return authLdap;
        }

        public void setAuthLdap(boolean v) {
            this.authLdap = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthHtpasswd() {
            return authHtpasswd;
        }

        public void setAuthHtpasswd(boolean v) {
            this.authHtpasswd = v;
            if (v) this.authProvider = true;
        }

        public boolean isAuthHtdigest() {
            return authHtdigest;
        }

        public void setAuthHtdigest(boolean v) {
            this.authHtdigest = v;
            if (v) this.authProvider = true;
        }

        // ── Backward-compatible stubs for removed features ──

        public boolean isDatabaseCassandra() {
            return databaseCassandra;
        }

        public void setDatabaseCassandra(boolean v) {
            this.databaseCassandra = v;
            if (v) this.database = true;
        }

        public boolean isDatabaseMongoDB() {
            return databaseMongoDB;
        }

        public void setDatabaseMongoDB(boolean v) {
            this.databaseMongoDB = v;
            if (v) this.database = true;
        }

        public boolean isDatabaseRedis() {
            return databaseRedis;
        }

        public void setDatabaseRedis(boolean v) {
            this.databaseRedis = v;
            if (v) this.database = true;
        }

        @Deprecated
        public boolean isMessagingAMQP() {
            return false;
        }

        @Deprecated
        public void setMessagingAMQP(boolean v) {}

        @Deprecated
        public boolean isMessagingMQTT() {
            return false;
        }

        @Deprecated
        public void setMessagingMQTT(boolean v) {}

        @Deprecated
        public boolean isCachingVertxHazelcast() {
            return false;
        }

        @Deprecated
        public void setCachingVertxHazelcast(boolean v) {}

        @Deprecated
        public boolean isMicroProfileLogging() {
            return false;
        }

        @Deprecated
        public void setMicroProfileLogging(boolean v) {}

        @Deprecated
        public boolean isMicroProfileZipkin() {
            return false;
        }

        @Deprecated
        public void setMicroProfileZipkin(boolean v) {}

        // Cloud
        public boolean isCloud() {
            return cloud;
        }

        public void setCloud(boolean cloud) {
            this.cloud = cloud;
        }

        public boolean isCloudServiceDiscovery() {
            return cloudServiceDiscovery;
        }

        public void setCloudServiceDiscovery(boolean v) {
            this.cloudServiceDiscovery = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudRuntimeAutoconfigure() {
            return cloudRuntimeAutoconfigure;
        }

        public void setCloudRuntimeAutoconfigure(boolean v) {
            this.cloudRuntimeAutoconfigure = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudServiceRegistry() {
            return cloudServiceRegistry;
        }

        public void setCloudServiceRegistry(boolean v) {
            this.cloudServiceRegistry = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudConsul() {
            return cloudConsul;
        }

        public void setCloudConsul(boolean v) {
            this.cloudConsul = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudConsulServiceResolver() {
            return cloudConsulServiceResolver;
        }

        public void setCloudConsulServiceResolver(boolean v) {
            this.cloudConsulServiceResolver = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudFaultTolerance() {
            return cloudFaultTolerance;
        }

        public void setCloudFaultTolerance(boolean v) {
            this.cloudFaultTolerance = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudGraphQL() {
            return cloudGraphQL;
        }

        public void setCloudGraphQL(boolean v) {
            this.cloudGraphQL = v;
            if (v) this.cloud = true;
        }

        public boolean isCloudMCP() {
            return cloudMCP;
        }

        public void setCloudMCP(boolean v) {
            this.cloudMCP = v;
            if (v) this.cloud = true;
        }
    }

    private String groupId;
    private String artifactId;
    private String version;
    private String description;
    private String url;
    private String scmConnection;
    private String scmDeveloperConnection;
    private String scmUrl;
    private String developerName;
    private String developerEmail;
    private String developerOrganization;
    private String developerOrganizationUrl;
    private boolean webApplication;
    private boolean databaseApplication;
    private boolean rabbitMQSupport;
    private boolean multiModuleProject;
    private boolean jmodPackaging;
    private boolean jlinkPackaging;
    private boolean nativeImagePackaging;

    public boolean isNativeImagePackaging() {
        return nativeImagePackaging;
    }

    public void setNativeImagePackaging(boolean value) {
        nativeImagePackaging = value;
    }

    private boolean useModitect = true; // true = Moditect, false = maven-jlink-plugin
    private boolean kotlin = false;

    public boolean isKotlin() {
        return kotlin;
    }

    public void setKotlin(boolean kotlin) {
        this.kotlin = kotlin;
    }

    private boolean useGradle = false; // true = Gradle, false = Maven

    // List of modules for multi-module projects
    private List<ModuleData> modules = new ArrayList<>();

    /**
     * Adds a new module to the project.
     *
     * @param name The display name of the module
     * @param artifactId The Maven artifact ID of the module
     * @return The newly created module data
     */
    public ModuleData addModule(String name, String artifactId) {
        ModuleData module = new ModuleData(name, artifactId);
        modules.add(module);
        return module;
    }

    /**
     * Removes a module from the project.
     *
     * @param module The module to remove
     */
    public void removeModule(ModuleData module) {
        modules.remove(module);
    }

    /**
     * Gets the list of modules.
     *
     * @return The list of modules
     */
    public List<ModuleData> getModules() {
        return modules;
    }

    /**
     * Initializes the modules list with a default app module if it's empty.
     */
    public void initializeModules() {
        if (modules.isEmpty() && multiModuleProject) {
            addModule("App Module", artifactId + "-app");
        }
    }

    public GuicedEEProjectWizardData() {
        // Default values
        groupId = "com.example";
        artifactId = "guicedee-app";
        version = "1.0-SNAPSHOT";
        description = "";
        url = "";
        scmConnection = "";
        scmDeveloperConnection = "";
        scmUrl = "";
        developerName = "";
        developerEmail = "";
        developerOrganization = "";
        developerOrganizationUrl = "";
        webApplication = false;
        databaseApplication = false;
        rabbitMQSupport = false;
        multiModuleProject = false;
        jmodPackaging = false;
        jlinkPackaging = false;
        useModitect = true;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getArtifactId() {
        return artifactId;
    }

    public void setArtifactId(String artifactId) {
        this.artifactId = artifactId;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public boolean isWebApplication() {
        return webApplication;
    }

    public void setWebApplication(boolean webApplication) {
        this.webApplication = webApplication;
    }

    public boolean isDatabaseApplication() {
        return databaseApplication;
    }

    public void setDatabaseApplication(boolean databaseApplication) {
        this.databaseApplication = databaseApplication;
    }

    public boolean isRabbitMQSupport() {
        return rabbitMQSupport;
    }

    public void setRabbitMQSupport(boolean rabbitMQSupport) {
        this.rabbitMQSupport = rabbitMQSupport;
    }

    public boolean isMultiModuleProject() {
        return multiModuleProject;
    }

    public void setMultiModuleProject(boolean multiModuleProject) {
        this.multiModuleProject = multiModuleProject;
    }

    public boolean isJmodPackaging() {
        return jmodPackaging;
    }

    public void setJmodPackaging(boolean jmodPackaging) {
        this.jmodPackaging = jmodPackaging;
    }

    public boolean isJlinkPackaging() {
        return jlinkPackaging;
    }

    public void setJlinkPackaging(boolean jlinkPackaging) {
        this.jlinkPackaging = jlinkPackaging;
    }

    public boolean isUseModitect() {
        return useModitect;
    }

    public void setUseModitect(boolean useModitect) {
        this.useModitect = useModitect;
    }

    public boolean isUseGradle() {
        return useGradle;
    }

    public void setUseGradle(boolean useGradle) {
        this.useGradle = useGradle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getScmConnection() {
        return scmConnection;
    }

    public void setScmConnection(String scmConnection) {
        this.scmConnection = scmConnection;
    }

    public String getScmDeveloperConnection() {
        return scmDeveloperConnection;
    }

    public void setScmDeveloperConnection(String scmDeveloperConnection) {
        this.scmDeveloperConnection = scmDeveloperConnection;
    }

    public String getScmUrl() {
        return scmUrl;
    }

    public void setScmUrl(String scmUrl) {
        this.scmUrl = scmUrl;
    }

    public String getDeveloperName() {
        return developerName;
    }

    public void setDeveloperName(String developerName) {
        this.developerName = developerName;
    }

    public String getDeveloperEmail() {
        return developerEmail;
    }

    public void setDeveloperEmail(String developerEmail) {
        this.developerEmail = developerEmail;
    }

    public String getDeveloperOrganization() {
        return developerOrganization;
    }

    public void setDeveloperOrganization(String developerOrganization) {
        this.developerOrganization = developerOrganization;
    }

    public String getDeveloperOrganizationUrl() {
        return developerOrganizationUrl;
    }

    public void setDeveloperOrganizationUrl(String developerOrganizationUrl) {
        this.developerOrganizationUrl = developerOrganizationUrl;
    }
}
