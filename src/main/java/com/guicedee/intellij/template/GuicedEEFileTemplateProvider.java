// SPDX-License-Identifier: Apache-2.0
package com.guicedee.intellij.template;

import com.intellij.ide.fileTemplates.FileTemplateDescriptor;
import com.intellij.ide.fileTemplates.FileTemplateGroupDescriptor;
import com.intellij.ide.fileTemplates.FileTemplateGroupDescriptorFactory;
import com.guicedee.intellij.GuicedIcons;

import javax.swing.*;

public class GuicedEEFileTemplateProvider implements FileTemplateGroupDescriptorFactory {
    public static final String GUICE_MODULE_TEMPLATE = "GuicedEEModule.java";
    public static final String PRE_STARTUP_TEMPLATE = "GuicedEEPreStartup.java";
    public static final String POST_STARTUP_TEMPLATE = "GuicedEEPostStartup.java";
    public static final String PRE_DESTROY_TEMPLATE = "GuicedEEPreDestroy.java";
    public static final String LOG4J_CONFIGURATOR_TEMPLATE = "GuicedEELog4JConfigurator.java";
    public static final String VERTX_STARTUP_TEMPLATE = "GuicedEEVertxStartup.java";
    public static final String VERTX_CONFIGURATOR_TEMPLATE = "GuicedEEVertxConfigurator.java";
    public static final String REST_SERVICE_TEMPLATE = "GuicedEERestService.java";
    public static final String REST_SERVICE_NO_SERVICE_TEMPLATE = "GuicedEERestServiceNoService.java";
    public static final String REST_SERVICE_WITH_SESSION_TEMPLATE = "GuicedEERestServiceWithSession.java";
    public static final String REST_SERVICE_IMPL_TEMPLATE = "GuicedEERestServiceImpl.java";
    public static final String REST_SERVICE_IMPL_WITH_SESSION_TEMPLATE = "GuicedEERestServiceImplWithSession.java";
    public static final String REST_SERVICE_IMPL_WITH_SESSION_PARAM_TEMPLATE =
            "GuicedEERestServiceImplWithSessionParam.java";
    public static final String REST_CLIENT_TEMPLATE = "GuicedEERestClient.java";
    public static final String PERSISTENCE_MODULE_TEMPLATE = "GuicedEEPersistenceModule.java";
    public static final String WEBSOCKET_CHANNEL_TEMPLATE = "GuicedEEWebSocketChannel.java";
    public static final String WEBSOCKET_MESSAGE_RECEIVER_TEMPLATE = "GuicedEEWebSocketMessageReceiver.java";
    public static final String WEBSOCKET_PRE_CONFIGURATION_TEMPLATE = "GuicedEEWebSocketPreConfiguration.java";
    public static final String WEBSOCKET_ON_PUBLISH_TEMPLATE = "GuicedEEWebSocketOnPublish.java";
    public static final String ROUTER_CONFIGURATION_TEMPLATE = "GuicedEERouterConfiguration.java";
    public static final String RABBITMQ_CONSUMER_TEMPLATE = "GuicedEERabbitMQConsumer.java";
    public static final String RABBITMQ_PUBLISHER_TEMPLATE = "GuicedEERabbitMQPublisher.java";
    public static final String RABBITMQ_CONNECTION_TEMPLATE = "GuicedEERabbitMQConnection.java";
    public static final String SCAN_MODULE_INCLUSIONS_TEMPLATE = "GuicedEEScanModuleInclusions.java";
    public static final String CONFIGURATOR_TEMPLATE = "GuicedEEConfigurator.java";
    public static final String FILE_CONTENTS_SCANNER_TEMPLATE = "GuicedEEFileContentsScanner.java";
    public static final String FILE_CONTENTS_PATTERN_SCANNER_TEMPLATE = "GuicedEEFileContentsPatternScanner.java";
    public static final String PACKAGE_CONTENTS_SCANNER_TEMPLATE = "GuicedEEPackageContentsScanner.java";
    public static final String PATH_CONTENTS_SCANNER_TEMPLATE = "GuicedEEPathContentsScanner.java";
    public static final String ON_CALL_SCOPE_ENTER_TEMPLATE = "GuicedEEOnCallScopeEnter.java";
    public static final String ON_CALL_SCOPE_EXIT_TEMPLATE = "GuicedEEOnCallScopeExit.java";
    public static final String KAFKA_CONSUMER_TEMPLATE = "GuicedEEKafkaConsumer.java";
    public static final String IBMMQ_CONSUMER_TEMPLATE = "GuicedEEIBMMQConsumer.java";
    public static final String AUTHENTICATION_PROVIDER_TEMPLATE = "GuicedEEAuthenticationProvider.java";
    public static final String AUTHORIZATION_PROVIDER_TEMPLATE = "GuicedEEAuthorizationProvider.java";
    public static final String MAIL_CLIENT_TEMPLATE = "GuicedEEMailClient.java";
    public static final String HEALTH_CHECK_TEMPLATE = "GuicedEEHealthCheck.java";
    public static final String READINESS_CHECK_TEMPLATE = "GuicedEEReadinessCheck.java";
    public static final String STARTUP_CHECK_TEMPLATE = "GuicedEEStartupCheck.java";
    public static final String HAZELCAST_SERVER_CONFIG_TEMPLATE = "GuicedEEHazelcastServerConfig.java";
    public static final String HAZELCAST_CLIENT_CONFIG_TEMPLATE = "GuicedEEHazelcastClientConfig.java";
    public static final String SOAP_SERVICE_INTERFACE_TEMPLATE = "GuicedEESoapServiceInterface.java";
    public static final String SOAP_SERVICE_IMPL_TEMPLATE = "GuicedEESoapServiceImpl.java";
    public static final String CASSANDRA_MODULE_TEMPLATE = "GuicedEECassandraModule.java";
    public static final String HTTP_PROXY_MODULE_TEMPLATE = "GuicedEEHttpProxyModule.java";
    public static final String MONGODB_MODULE_TEMPLATE = "GuicedEEMongoDBModule.java";
    public static final String REDIS_MODULE_TEMPLATE = "GuicedEERedisModule.java";
    public static final String GRPC_MODULE_TEMPLATE = "GuicedEEGrpcModule.java";
    public static final String GRAPHQL_SCHEMA_PROVIDER_TEMPLATE = "GuicedEEGraphQLSchemaProvider.java";
    public static final String GRAPHQL_DATALOADER_PROVIDER_TEMPLATE = "GuicedEEGraphQLDataLoaderProvider.java";
    public static final String RUNTIME_ENVIRONMENT_PROVIDER_TEMPLATE = "GuicedEERuntimeEnvironmentProvider.java";
    public static final String SERVICE_REGISTRY_PROVIDER_TEMPLATE = "GuicedEEServiceRegistryProvider.java";
    public static final String SERVICE_STATUS_CHANGE_LISTENER_TEMPLATE = "GuicedEEServiceStatusChangeListener.java";
    public static final String AUTH_OAUTH2_TEMPLATE = "GuicedEEAuthOAuth2.java";
    public static final String AUTH_JWT_TEMPLATE = "GuicedEEAuthJwt.java";
    public static final String AUTH_ABAC_TEMPLATE = "GuicedEEAuthAbac.java";
    public static final String AUTH_OTP_TEMPLATE = "GuicedEEAuthOtp.java";
    public static final String AUTH_PROPERTY_FILE_TEMPLATE = "GuicedEEAuthPropertyFile.java";
    public static final String AUTH_LDAP_TEMPLATE = "GuicedEEAuthLdap.java";
    public static final String AUTH_HTPASSWD_TEMPLATE = "GuicedEEAuthHtpasswd.java";
    public static final String AUTH_HTDIGEST_TEMPLATE = "GuicedEEAuthHtdigest.java";

    private static final Icon GUICEDEE_ICON = GuicedIcons.Logo;

    @Override
    public FileTemplateGroupDescriptor getFileTemplatesDescriptor() {
        FileTemplateGroupDescriptor group = new FileTemplateGroupDescriptor("Guiced", GUICEDEE_ICON);

        group.addTemplate(new FileTemplateDescriptor(GUICE_MODULE_TEMPLATE, GUICEDEE_ICON));

        // Create Messaging subgroup
        FileTemplateGroupDescriptor messagingGroup = new FileTemplateGroupDescriptor("Messaging", GUICEDEE_ICON);
        group.addTemplate(messagingGroup);

        messagingGroup.addTemplate(new FileTemplateDescriptor(RABBITMQ_CONNECTION_TEMPLATE, GUICEDEE_ICON));
        messagingGroup.addTemplate(new FileTemplateDescriptor(RABBITMQ_CONSUMER_TEMPLATE, GUICEDEE_ICON));
        messagingGroup.addTemplate(new FileTemplateDescriptor(RABBITMQ_PUBLISHER_TEMPLATE, GUICEDEE_ICON));
        messagingGroup.addTemplate(new FileTemplateDescriptor(KAFKA_CONSUMER_TEMPLATE, GUICEDEE_ICON));
        messagingGroup.addTemplate(new FileTemplateDescriptor(IBMMQ_CONSUMER_TEMPLATE, GUICEDEE_ICON));

        // Create Web subgroup
        FileTemplateGroupDescriptor webGroup = new FileTemplateGroupDescriptor("Web", GUICEDEE_ICON);
        group.addTemplate(webGroup);

        webGroup.addTemplate(new FileTemplateDescriptor(ROUTER_CONFIGURATION_TEMPLATE, GUICEDEE_ICON));
        webGroup.addTemplate(new FileTemplateDescriptor(HTTP_PROXY_MODULE_TEMPLATE, GUICEDEE_ICON));
        webGroup.addTemplate(new FileTemplateDescriptor(GRPC_MODULE_TEMPLATE, GUICEDEE_ICON));

        // GraphQL subgroup under Web
        FileTemplateGroupDescriptor graphqlGroup = new FileTemplateGroupDescriptor("GraphQL", GUICEDEE_ICON);
        webGroup.addTemplate(graphqlGroup);

        graphqlGroup.addTemplate(new FileTemplateDescriptor(GRAPHQL_SCHEMA_PROVIDER_TEMPLATE, GUICEDEE_ICON));
        graphqlGroup.addTemplate(new FileTemplateDescriptor(GRAPHQL_DATALOADER_PROVIDER_TEMPLATE, GUICEDEE_ICON));

        // REST subgroup under Web
        FileTemplateGroupDescriptor restGroup = new FileTemplateGroupDescriptor("REST", GUICEDEE_ICON);
        webGroup.addTemplate(restGroup);

        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_NO_SERVICE_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_WITH_SESSION_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_IMPL_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_IMPL_WITH_SESSION_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_SERVICE_IMPL_WITH_SESSION_PARAM_TEMPLATE, GUICEDEE_ICON));
        restGroup.addTemplate(new FileTemplateDescriptor(REST_CLIENT_TEMPLATE, GUICEDEE_ICON));

        // SOAP subgroup under Web
        FileTemplateGroupDescriptor soapGroup = new FileTemplateGroupDescriptor("SOAP", GUICEDEE_ICON);
        webGroup.addTemplate(soapGroup);

        soapGroup.addTemplate(new FileTemplateDescriptor(SOAP_SERVICE_INTERFACE_TEMPLATE, GUICEDEE_ICON));
        soapGroup.addTemplate(new FileTemplateDescriptor(SOAP_SERVICE_IMPL_TEMPLATE, GUICEDEE_ICON));

        // WebSockets subgroup under Web
        FileTemplateGroupDescriptor webSocketsGroup = new FileTemplateGroupDescriptor("WebSockets", GUICEDEE_ICON);
        webGroup.addTemplate(webSocketsGroup);

        webSocketsGroup.addTemplate(new FileTemplateDescriptor(WEBSOCKET_CHANNEL_TEMPLATE, GUICEDEE_ICON));
        webSocketsGroup.addTemplate(new FileTemplateDescriptor(WEBSOCKET_MESSAGE_RECEIVER_TEMPLATE, GUICEDEE_ICON));
        webSocketsGroup.addTemplate(new FileTemplateDescriptor(WEBSOCKET_PRE_CONFIGURATION_TEMPLATE, GUICEDEE_ICON));
        webSocketsGroup.addTemplate(new FileTemplateDescriptor(WEBSOCKET_ON_PUBLISH_TEMPLATE, GUICEDEE_ICON));

        // Auth subgroup under Web
        FileTemplateGroupDescriptor authGroup = new FileTemplateGroupDescriptor("Auth", GUICEDEE_ICON);
        webGroup.addTemplate(authGroup);

        authGroup.addTemplate(new FileTemplateDescriptor(AUTHENTICATION_PROVIDER_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTHORIZATION_PROVIDER_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_OAUTH2_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_JWT_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_ABAC_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_OTP_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_PROPERTY_FILE_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_LDAP_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_HTPASSWD_TEMPLATE, GUICEDEE_ICON));
        authGroup.addTemplate(new FileTemplateDescriptor(AUTH_HTDIGEST_TEMPLATE, GUICEDEE_ICON));

        // Create Database subgroup (3rd feature)
        FileTemplateGroupDescriptor databaseGroup = new FileTemplateGroupDescriptor("Database", GUICEDEE_ICON);
        group.addTemplate(databaseGroup);

        databaseGroup.addTemplate(new FileTemplateDescriptor(PERSISTENCE_MODULE_TEMPLATE, GUICEDEE_ICON));
        databaseGroup.addTemplate(new FileTemplateDescriptor(MONGODB_MODULE_TEMPLATE, GUICEDEE_ICON));
        databaseGroup.addTemplate(new FileTemplateDescriptor(CASSANDRA_MODULE_TEMPLATE, GUICEDEE_ICON));
        databaseGroup.addTemplate(new FileTemplateDescriptor(REDIS_MODULE_TEMPLATE, GUICEDEE_ICON));

        // Create Mail subgroup
        FileTemplateGroupDescriptor mailGroup = new FileTemplateGroupDescriptor("Mail", GUICEDEE_ICON);
        group.addTemplate(mailGroup);

        mailGroup.addTemplate(new FileTemplateDescriptor(MAIL_CLIENT_TEMPLATE, GUICEDEE_ICON));

        // Create MicroProfile subgroup
        FileTemplateGroupDescriptor microProfileGroup = new FileTemplateGroupDescriptor("MicroProfile", GUICEDEE_ICON);
        group.addTemplate(microProfileGroup);

        microProfileGroup.addTemplate(new FileTemplateDescriptor(HEALTH_CHECK_TEMPLATE, GUICEDEE_ICON));
        microProfileGroup.addTemplate(new FileTemplateDescriptor(READINESS_CHECK_TEMPLATE, GUICEDEE_ICON));
        microProfileGroup.addTemplate(new FileTemplateDescriptor(STARTUP_CHECK_TEMPLATE, GUICEDEE_ICON));

        // Create Hazelcast subgroup
        FileTemplateGroupDescriptor hazelcastGroup = new FileTemplateGroupDescriptor("Hazelcast", GUICEDEE_ICON);
        group.addTemplate(hazelcastGroup);

        hazelcastGroup.addTemplate(new FileTemplateDescriptor(HAZELCAST_SERVER_CONFIG_TEMPLATE, GUICEDEE_ICON));
        hazelcastGroup.addTemplate(new FileTemplateDescriptor(HAZELCAST_CLIENT_CONFIG_TEMPLATE, GUICEDEE_ICON));

        // Create Cloud subgroup
        FileTemplateGroupDescriptor cloudGroup = new FileTemplateGroupDescriptor("Cloud", GUICEDEE_ICON);
        group.addTemplate(cloudGroup);

        cloudGroup.addTemplate(new FileTemplateDescriptor(RUNTIME_ENVIRONMENT_PROVIDER_TEMPLATE, GUICEDEE_ICON));
        cloudGroup.addTemplate(new FileTemplateDescriptor(SERVICE_REGISTRY_PROVIDER_TEMPLATE, GUICEDEE_ICON));
        cloudGroup.addTemplate(new FileTemplateDescriptor(SERVICE_STATUS_CHANGE_LISTENER_TEMPLATE, GUICEDEE_ICON));

        // Add separator
        group.addTemplate(new FileTemplateDescriptor("", null));

        // Create Hooks subgroup
        FileTemplateGroupDescriptor hooksGroup = new FileTemplateGroupDescriptor("Hooks", GUICEDEE_ICON);
        group.addTemplate(hooksGroup);

        hooksGroup.addTemplate(new FileTemplateDescriptor(PRE_STARTUP_TEMPLATE, GUICEDEE_ICON));
        hooksGroup.addTemplate(new FileTemplateDescriptor(POST_STARTUP_TEMPLATE, GUICEDEE_ICON));
        hooksGroup.addTemplate(new FileTemplateDescriptor(VERTX_STARTUP_TEMPLATE, GUICEDEE_ICON));
        hooksGroup.addTemplate(new FileTemplateDescriptor(VERTX_CONFIGURATOR_TEMPLATE, GUICEDEE_ICON));

        // Create Lifecycle group for service loaders
        FileTemplateGroupDescriptor lifecycleGroup = new FileTemplateGroupDescriptor("Lifecycle", GUICEDEE_ICON);
        group.addTemplate(lifecycleGroup);

        lifecycleGroup.addTemplate(new FileTemplateDescriptor(SCAN_MODULE_INCLUSIONS_TEMPLATE, GUICEDEE_ICON));
        lifecycleGroup.addTemplate(new FileTemplateDescriptor(WEBSOCKET_MESSAGE_RECEIVER_TEMPLATE, GUICEDEE_ICON));

        FileTemplateGroupDescriptor kotlin = new FileTemplateGroupDescriptor("Kotlin", GUICEDEE_ICON);
        group.addTemplate(kotlin);
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEAuthenticationProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEAuthorizationProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEECassandraModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEConfigurator.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEFileContentsPatternScanner.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEFileContentsScanner.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEGraphQLDataLoaderProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEGraphQLSchemaProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEGrpcModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEHazelcastClientConfig.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEHazelcastServerConfig.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEHealthCheck.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEHttpProxyModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEIBMMQConsumer.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEKafkaConsumer.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEELog4JConfigurator.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEMailClient.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEMongoDBModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEOnCallScopeEnter.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEOnCallScopeExit.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPackageContentsScanner.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPathContentsScanner.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPersistenceModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPostStartup.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPreDestroy.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEPreStartup.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERabbitMQConsumer.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERabbitMQPublisher.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEReadinessCheck.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERedisModule.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestClient.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestService.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestServiceImpl.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestServiceImplWithSession.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestServiceImplWithSessionParam.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestServiceNoService.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERestServiceWithSession.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERouterConfiguration.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEERuntimeEnvironmentProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEScanModuleInclusions.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEServiceRegistryProvider.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEServiceStatusChangeListener.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEESoapServiceImpl.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEESoapServiceInterface.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEStartupCheck.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEVertxConfigurator.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEVertxStartup.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEWebSocketChannel.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEWebSocketMessageReceiver.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEWebSocketOnPublish.kt", GUICEDEE_ICON));
        kotlin.addTemplate(new FileTemplateDescriptor("GuicedEEWebSocketPreConfiguration.kt", GUICEDEE_ICON));
        return group;
    }
}
