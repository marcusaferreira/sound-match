package br.com.alura.cursos.desafio.soundmatch.infra.converter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DataConverterTest {

    private final DataConverter converter = new DataConverter();

    @Test
    void convertsJsonIntoRequestedType() {
        Artist artist = converter.convert(
                """
                        {"name":"Radiohead","listeners":1200}
                        """,
                Artist.class);

        assertEquals("Radiohead", artist.name());
        assertEquals(1200, artist.listeners());
    }

    @Test
    void wrapsInvalidJsonInDescriptiveException() {
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> converter.convert("{invalid json}", Artist.class));

        assertEquals(
                "Failed to convert JSON to " + Artist.class.getName(),
                exception.getMessage());
        assertNotNull(exception.getCause());
    }

    private record Artist(String name, int listeners) {
    }
}
