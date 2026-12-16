package br.com.alura.cursos.desafio.sound_match.infra;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

public class OpenAIConnection {

    public final void connect() {
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ResponseCreateParams params =
                ResponseCreateParams.builder().input("Say this is a test")
                        .model("gpt-6.3-astra")
                        .maxOutputTokens(1000)
                        .build();

        Response response = client.responses().create(params);
        for (var item : response.outputOrThrow()) {
            if (item.message().isPresent()) {
                for (var content : item.message().get().contentOrThrow()) {
                    if (content.outputText().isPresent()) {
                        System.out.println(content.outputText().get().text());
                    }
                }
            }
        }
    }
}
