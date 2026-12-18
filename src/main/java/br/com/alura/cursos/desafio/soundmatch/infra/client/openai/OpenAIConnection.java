package br.com.alura.cursos.desafio.soundmatch.infra.client.openai;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

public class OpenAIConnection {

    public static String connect(String prompt) {
        OpenAIClient client = OpenAIOkHttpClient.fromEnv();

        ResponseCreateParams params = ResponseCreateParams.builder().input(prompt).model("gpt-6.3-astra").build();

        StringBuilder result = new StringBuilder();
        Response response = client.responses().create(params);
        for (var item : response.outputOrThrow()) {
            if (item.message().isPresent()) {
                for (var content : item.message().get().contentOrThrow()) {
                    if (content.outputText().isPresent()) {
                        System.out.println(content.outputText().get().text());
                        result.append(content.outputText().get().text());
                    }
                }
            }
        }
        return result.toString();
    }
}
