package br.com.alura.cursos.desafio.soundmatch;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoundMatchApplication implements CommandLineRunner {

	private final String audioDBURL;

	public SoundMatchApplication(@Value("${audiodb.api.url}") String audioDBURL) {
		this.audioDBURL = audioDBURL;
	}

	public static void main(String[] args) {
		SpringApplication.run(SoundMatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		new Menu(audioDBURL).show();

	}
}
