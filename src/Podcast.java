public class Podcast {
    private String title;
    private String host;
    private String genre;
    private int durationMinutes;
    private int year;

    public Podcast(String title, String host, String genre, int durationMinutes, int year) {
        this.title = title;
        this.host = host;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.year = year;
    }

    // Getters only to keep it simple
    public String getTitle() {
        return title;
    }

    public String getHost() {
        return host;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        // Simple formatted line for console output
        return title + " | " + host + " | " + genre + " | " + durationMinutes + " min | " + year;
    }
}
