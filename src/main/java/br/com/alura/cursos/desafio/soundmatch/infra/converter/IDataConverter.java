package br.com.alura.cursos.desafio.soundmatch.infra.converter;

public interface IDataConverter {

    <T> T convert(String json, Class<T> type);
}
