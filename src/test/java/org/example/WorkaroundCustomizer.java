package org.example;

import org.springframework.boot.resttestclient.autoconfigure.RestTestClientBuilderCustomizer;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers;
import org.springframework.test.web.servlet.client.RestTestClient;

/**
 * Workaround with RestTestClientBuilderCustomizer.
 * <p>
 * Because SecurityMockMvcConfigurers is not automatic configured.
 */
@Configuration
public class WorkaroundCustomizer implements RestTestClientBuilderCustomizer {

    @Override
    public void customize(RestTestClient.Builder<?> builder) {
        if (builder instanceof RestTestClient.WebAppContextSetupBuilder webAppContextSetupBuilder) {
            webAppContextSetupBuilder.configureServer(
                    mockMvc -> mockMvc.apply(SecurityMockMvcConfigurers.springSecurity())
            );
        }
    }
}