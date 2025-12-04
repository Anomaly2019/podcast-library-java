import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PodcastLibrary {

    private List<Podcast> podcasts = new ArrayList<>();

    // Add a podcast to the list
    public void addPodcast(Podcast podcast) {
        podcasts.add(podcast);
    }

    // Load from parsed lines (you can call this from a FileLoader)
    public void addPodcastFromLine(String line) {
        // Example format: title;host;genre;duration;year
        if (line == null || line.trim().isEmpty()) {
            return; // skip empty lines
        }

        String[] parts = line.split(";");
        if (parts.length < 5) {
            System.out.println("Skipping invalid line: " + line);
            return;
        }

        String title = parts[0].trim();
        String host = parts[1].trim();
        String genre = parts[2].trim();

        try {
            int duration = Integer.parseInt(parts[3].trim());
            int year = Integer.parseInt(parts[4].trim());
            addPodcast(new Podcast(title, host, genre, duration, year));
        } catch (NumberFormatException e) {
            System.out.println("Skipping line with invalid numbers: " + line);
        }
    }

    // Simple search by year
    public List<Podcast> findByYear(int year) {
        List<Podcast> result = new ArrayList<>();
        for (Podcast p : podcasts) {
            if (p.getYear() == year) {
                result.add(p);
            }
        }
        return result;
    }

    // Simple search by genre (case-insensitive)
    public List<Podcast> findByGenre(String genre) {
        List<Podcast> result = new ArrayList<>();
        String target = genre.toLowerCase();
        for (Podcast p : podcasts) {
            if (p.getGenre().toLowerCase().equals(target)) {
                result.add(p);
            }
        }
        return result;
    }

    // Optional: search by host
    public List<Podcast> findByHost(String host) {
        List<Podcast> result = new ArrayList<>();
        String target = host.toLowerCase();
        for (Podcast p : podcasts) {
            if (p.getHost().toLowerCase().contains(target)) {
                result.add(p);
            }
        }
        return result;
    }

    // Optional: count by genre
    public int countByGenre(String genre) {
        int count = 0;
        String target = genre.toLowerCase();
        for (Podcast p : podcasts) {
            if (p.getGenre().toLowerCase().equals(target)) {
                count++;
            }
        }
        return count;
    }

    // Optional: sort by year (ascending)
    public void sortByYear() {
        Collections.sort(podcasts, new Comparator<Podcast>() {
            @Override
            public int compare(Podcast p1, Podcast p2) {
                return Integer.compare(p1.getYear(), p2.getYear());
            }
        });
    }

    public List<Podcast> getAll() {
        return podcasts;
    }
}
