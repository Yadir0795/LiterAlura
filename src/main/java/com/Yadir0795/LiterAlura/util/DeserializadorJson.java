package com.Yadir0795.LiterAlura.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

public class DeserializadorJson {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> T deJsonAObjeto(String json, Class<T> clase) {
        try {
            return objectMapper.readValue(json, clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al convertir JSON a objeto", e);
        }
    }
}
