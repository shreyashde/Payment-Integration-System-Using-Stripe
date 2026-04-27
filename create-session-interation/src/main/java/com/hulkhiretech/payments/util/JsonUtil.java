package com.hulkhiretech.payments.util;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class JsonUtil {

    private final ObjectMapper objectMapper;

    public <T> T convertJsonToObject(String jsonString, Class<T> clazz) {
        try {
            if (jsonString == null || clazz == null) {
                log.debug("convertJsonToObject called with null input jsonString or clazz: jsonString={}, clazz={}", jsonString, clazz);
                return null;
            }
            T result = objectMapper.readValue(jsonString, clazz);
            log.debug("Successfully converted json to object of type {}", clazz.getName());
            return result;
        } catch (Exception e) {
            log.error("Error converting JSON to object for class {}: {}", clazz != null ? clazz.getName() : "null", e.getMessage(), e);
            return null;
        }
    }

    public String convertObjectToJson(Object object) {
        try {
            if (object == null) {
                log.debug("convertObjectToJson called with null object");
                return null;
            }
            String json = objectMapper.writeValueAsString(object);
            log.debug("Successfully converted object of type {} to json", object.getClass().getName());
            return json;
        } catch (Exception e) {
            log.error("Error converting object to JSON for object type {}: {}", object != null ? object.getClass().getName() : "null", e.getMessage(), e);
            return null;
        }
    }
}