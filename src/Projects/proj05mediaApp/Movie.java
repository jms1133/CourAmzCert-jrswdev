package Projects.proj05mediaApp;

public class Movie extends Media {
    int durationInMinutes;

    public Movie(String title, String creator, int durationInMinutes) {
        super(title, creator);
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    public void play() {
        System.out.printf("Watching %s directed by %s. Duration: %d.\n", title, creator, durationInMinutes);
    }
}
