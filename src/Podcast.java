public class Podcast {
    private String title;
    private String host;
    private int episodes;

    public Podcast(String title, String host, int episodes) {
        this.title = title;
        this.host = host;
        this.episodes = episodes;
    }

    public String getTitle() {
        return title;
    }

    public String getHost() {
        return host;
    }

    public int getEpisodes() {
        return episodes;
    }

    @Override
    public String toString() {
        return "Podcast{" +
                "title='" + title + '\'' +
                ", host='" + host + '\'' +
                ", episodes=" + episodes +
                '}';
    }
}
