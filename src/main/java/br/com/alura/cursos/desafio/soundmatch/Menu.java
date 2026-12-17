package br.com.alura.cursos.desafio.soundmatch;

import java.util.*;
import br.com.alura.cursos.desafio.soundmatch.infra.converter.DataConverter;
import br.com.alura.cursos.desafio.soundmatch.infra.client.APIConsumer;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final APIConsumer apiConsumer = new APIConsumer();
    private final DataConverter dataConverter = new DataConverter();

    private final String audioDBURL;

    public Menu(String audioDBURL) {
        this.audioDBURL = audioDBURL;
    }

    public void show() {
        System.out.println("Welcome to Sound Match:");

        var separator = "\n==================================\n";
        var selectedOption = 0;

        do {
            System.out.println(separator);
            System.out.println("Please select an option:");
            System.out.println("1. Option 1");
            System.out.println("2. Option 2");
            System.out.println("3. Option 3");
            System.out.println("9. Exit");

            // Read user input
            try {
                selectedOption = scanner.nextInt();
            } catch (Exception e) {
                selectedOption = 0;
                scanner.nextLine(); // Clear the invalid input
            }

        } while (selectedOption != 9);
        System.out.println("Exiting...");
    }

}
