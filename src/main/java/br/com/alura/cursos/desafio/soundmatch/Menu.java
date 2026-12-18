package br.com.alura.cursos.desafio.soundmatch;

import java.util.*;
import br.com.alura.cursos.desafio.soundmatch.infra.converter.DataConverter;
import br.com.alura.cursos.desafio.soundmatch.infra.client.APIConsumer;
import br.com.alura.cursos.desafio.soundmatch.infra.client.openai.OpenAIConnection;

public class Menu {
    private static final String separator = "\n==================================\n";

    private final Scanner scanner = new Scanner(System.in);
    private final APIConsumer apiConsumer = new APIConsumer();
    private final DataConverter dataConverter = new DataConverter();

    private final String audioDBURL;

    public Menu(String audioDBURL) {
        this.audioDBURL = audioDBURL;
    }

    public void show() {
        System.out.println("Welcome to Sound Match:");

        var selectedOption = 0;

        do {
            System.out.println(separator);
            System.out.println("Please select an option:");
            System.out.println("1. Do you want to search about an artist?");
            System.out.println("2. Do you want to search data about an artist?");
            System.out.println("3. Option 3");
            System.out.println("9. Exit");

            // Read user input
            try {
                selectedOption = scanner.nextInt();

                switch (selectedOption) {
                    case 1:
                        searchAboutArtist();
                        break;
                    case 2:
                        searchDataAboutArtist();
                        break;
                    case 3:
                        System.out.println("Option 3 selected");
                        break;
                    case 9:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                        break;
                }

            } catch (Exception e) {
                selectedOption = 0;
                scanner.nextLine(); // Clear the invalid input
            }

        } while (selectedOption != 9);
        System.out.println("Exiting...");
    }

    private void searchAboutArtist() {
        System.out.println("Enter the artist's name:");
        scanner.nextLine(); // Consume the newline left-over
        var artistName = scanner.nextLine();

        String basicArtistPrompt = "Make a little summary about " + artistName;
        System.out.println("Searching for information about " + artistName + "...");
        OpenAIConnection.connect(basicArtistPrompt);

        System.out.println("\nFinished searching for information about " + artistName + ".");
        System.out.println(separator);

        System.out.println("Do you want to import the information about " + artistName + "? (yes/no) ");
        var importOption = scanner.nextLine();
        if (importOption.equalsIgnoreCase("yes") || importOption.equalsIgnoreCase("y")) {
            System.out.println("Importing information about " + artistName + "...");
            importArtistInformation(artistName);
        } else {
            System.out.println("Information about " + artistName + " was not imported.");
        }
    }

    private void importArtistInformation(String artistName) {
        System.out.println("Importing information about " + artistName + "...");

        String formattedArtistName = artistName.replace(" ", "+");
        var json = apiConsumer.getData(audioDBURL + "?s=" + formattedArtistName);
        System.out.println("Received JSON data: " + json);
    }

    private void searchDataAboutArtist() {
        System.out.println("Enter the artist's name to search data:");
        scanner.nextLine(); // Consume the newline left-over
        var artistName = scanner.nextLine();

        importArtistInformation(artistName);
    }
}
