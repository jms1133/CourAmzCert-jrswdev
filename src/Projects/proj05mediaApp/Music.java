package Projects.proj05mediaApp;

public class Music extends Media {
    String genre;

    public Music(String title, String creator, String genre) {
        super(title, creator);
        this.genre = genre;
    }

    @Override
    public void play() {
        System.out.printf("Listening to %s by %s in the %s genre.\n", title, creator, genre);
    }
}
