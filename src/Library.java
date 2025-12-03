import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Podcast> podcasts;

    public Library() {
        podcasts = new ArrayList<>();
    }

    public void addPodcast(Podcast podcast) {
        podcasts.add(podcast);
    }

    public void listAll() {
        if (podcasts.isEmpty()) {
            System.out.println("No podcasts in the library.");
        } else {
            for (Podcast p : podcasts) {
                System.out.println(p);
            }
        }
    }

    public void searchByTitle(String keyword) {
        boolean found = false;
        for (Podcast p : podcasts) {
            if (p.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found)
            System.out.println("No podcast found with that keyword.");
    }
}
