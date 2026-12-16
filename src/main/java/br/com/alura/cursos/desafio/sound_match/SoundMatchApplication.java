package br.com.alura.cursos.desafio.sound_match;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.alura.cursos.desafio.sound_match.infra.OpenAIConnection;

@SpringBootApplication
public class SoundMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SoundMatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		new OpenAIConnection().connect();
		
	}
}
