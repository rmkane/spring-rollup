package org.acme.dashboard.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import org.acme.dashboard.model.Role;

@Tag("integration")
class RollupControllerTest {

    private static final Path OUTPUT_DIR = Paths.get("target/integration-output");

    @BeforeAll
    static void setUp() throws IOException {
        Files.createDirectories(OUTPUT_DIR);
    }

    @Test
    void testRollup() throws IOException {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        HttpEntity<List<String>> request = new HttpEntity<>(
                List.of("USER", "MODERATOR"),
                headers);

        Role response = restTemplate.postForObject(
                "http://localhost:8080/api/v1/rollup",
                request,
                Role.class);

        assertNotNull(response);
        assertEquals(Role.MODERATOR, response);

        writeResponse(response.name(), "response.txt");
    }

    private static void writeResponse(String response, String filename) throws IOException {
        Files.writeString(OUTPUT_DIR.resolve(filename), response, StandardCharsets.UTF_8);
    }
}
