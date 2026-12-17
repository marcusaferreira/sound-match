package br.com.alura.cursos.desafio.soundmatch.infra.converter;

import com.fasterxml.jackson.databind.ObjectMapper;

public class DataConverter implements IDataConverter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public <T> T convert(String json, Class<T> type) {
        // Implement the conversion logic here
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON to " + type.getName(), e);
        }
    }
}
