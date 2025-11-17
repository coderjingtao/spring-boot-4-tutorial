package com.codeandcry.restapi.donuts;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@Component
public class JsonDataLoader implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(JsonDataLoader.class);
    private static final String JSON_PATH = "classpath:/data/donuts-menu.json";

    private final JsonMapper jsonMapper;
    private final ResourceLoader resourceLoader;
    private List<Donut> donuts;

    public JsonDataLoader(JsonMapper jsonMapper, ResourceLoader resourceLoader) {
        this.jsonMapper = jsonMapper;
        this.resourceLoader = resourceLoader;
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("Loading Donuts from {}", JSON_PATH);

        try {
            Resource resource = resourceLoader.getResource(JSON_PATH);
            if (!resource.exists()) {
                log.error("Donuts file not found {}", JSON_PATH);
                return;
            }

            this.donuts = jsonMapper.readValue(resource.getInputStream(), new TypeReference<>() {
            });
            this.donuts.forEach(donut -> {
                log.info(donut.toString());
            });

            validateJsonSerialization(this.donuts);

        } catch (JacksonException e) {
            log.error("Error loading Donuts: {}", e.getMessage());
        }
    }

    public List<Donut> getDonuts() {
        return donuts;
    }

    private void validateJsonSerialization(List<Donut> donuts) {
        try {
            String json = jsonMapper.writeValueAsString(donuts);
            System.out.println(json);
        } catch (JacksonException e) {
            log.error("Error serializing Donuts: {}", e.getMessage());
        }
    }
}
