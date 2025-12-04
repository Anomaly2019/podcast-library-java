import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        PodcastLibrary library = new PodcastLibrary();
        loadFromFile("podcasts.txt", library);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showAll(library);
                    break;
                case "2":
                    searchByYear(scanner, library);
                    break;
                case "3":
                    searchByGenre(scanner, library);
                    break;
                case "4":
                    searchByHost(scanner, library); // optional
                    break;
                case "5":
                    countByGenre(scanner, library); // optional
                    break;
                case "6":
                    library.sortByYear(); // optional
                    System.out.println("Podcasts sorted by year.");
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option, please try again.");
            }
        }

        scanner.close();
    }

    private static void loadFromFile(String fileName, PodcastLibrary library) {
        // Simple file loading, line by line
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                library.addPodcastFromLine(line);
            }
        } catch (IOException e) {
            System.out.println("Could not load file: " + fileName);
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Podcast Library ---");
        System.out.println("1. Show all podcasts");
        System.out.println("2. Search by year");
        System.out.println("3. Search by genre");
        System.out.println("4. Search by host");
        System.out.println("5. Count podcasts by genre");
        System.out.println("6. Sort by year");
        System.out.println("0. Exit");
        System.out.print("Choice: ");
    }

    private static void showAll(PodcastLibrary library) {
        for (Podcast p : library.getAll()) {
            System.out.println(p);
        }
    }

    private static void searchByYear(Scanner scanner, PodcastLibrary library) {
        System.out.print("Year: ");
        String input = scanner.nextLine();
        try {
            int year = Integer.parseInt(input);
            List<Podcast> result = library.findByYear(year);
            printResult(result);
        } catch (NumberFormatException e) {
            System.out.println("Invalid year.");
        }
    }

    private static void searchByGenre(Scanner scanner, PodcastLibrary library) {
        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        List<Podcast> result = library.findByGenre(genre);
        printResult(result);
    }

    private static void searchByHost(Scanner scanner, PodcastLibrary library) {
        System.out.print("Host: ");
        String host = scanner.nextLine();
        List<Podcast> result = library.findByHost(host);
        printResult(result);
    }

    private static void countByGenre(Scanner scanner, PodcastLibrary library) {
        System.out.print("Genre to count: ");
        String genre = scanner.nextLine();
        int count = library.countByGenre(genre);
        System.out.println("Podcasts in genre \"" + genre + "\": " + count);
    }

    private static void printResult(List<Podcast> podcasts) {
        if (podcasts.isEmpty()) {
            System.out.println("No podcasts found.");
        } else {
            for (Podcast p : podcasts) {
                System.out.println(p);
            }
        }
    }
}
