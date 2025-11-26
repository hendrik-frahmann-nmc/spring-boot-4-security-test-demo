package org.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest
@AutoConfigureRestTestClient
public class DemoControllerTest {

    @Autowired
    RestTestClient restTestClient;

    @Test
    void test() {
        restTestClient.get().uri("/hello")
                .exchange()
                .expectStatus().isUnauthorized();
    }

}
