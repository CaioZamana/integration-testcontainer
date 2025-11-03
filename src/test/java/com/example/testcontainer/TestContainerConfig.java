package com.example.testcontainer;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Profile;
import org.testcontainers.containers.OracleContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
@Profile("oracle")
public class TestContainerConfig {

    @ServiceConnection
    static OracleContainer oracle =
            new OracleContainer(DockerImageName.parse("gvenzl/oracle-xe:21-slim-faststart"))
                    .withDatabaseName("testdb")
                    .withUsername("testuser")
                    .withPassword("testpass");
}