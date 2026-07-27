package com.example.springidp;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.spring.SpringIdpApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

@SpringBootTest(classes = SpringIdpApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SpringIdpApplicationTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void healthEndpointReturnsUp() {
        String body = this.restTemplate.getForObject("/api/health", String.class);
        assertThat(body).contains("UP");
    }
}
