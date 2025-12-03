import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        // Sample podcasts
        lib.addPodcast(new Podcast("Java Basics", "Alice", 12));
        lib.addPodcast(new Podcast("Web Dev Tips", "Bob", 8));
        lib.addPodcast(new Podcast("AI Today", "Charlie", 15));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nPodcast Library");
            System.out.println("1. List all podcasts");
            System.out.println("2. Search by title");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    lib.listAll();
                    break;
                case "2":
                    System.out.print("Enter title keyword: ");
                    String keyword = sc.nextLine();
                    lib.searchByTitle(keyword);
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option, try again.");
            }
        }
    }
}
