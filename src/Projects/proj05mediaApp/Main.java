package Projects.proj05mediaApp;

public class Main {
    public static void main(String[] args) {

        // Create a new Book object
        Book metamorfosisBook = new Book("Metamorfosis", "Kafka", 150);
        // Create a new Movie object
        Movie inceptionMovie = new Movie("Inception", "Nolan", 148);
        // Create a new Music object
        Music imagineMusic = new Music("Imagine", "John Lennon", "Rock");

        // Create a MediaLibrary object
        MediaLibrary library = new MediaLibrary();

        // Add the media items to the library and store the returned objects as a Media type
        Media addedBook = library.addMedia(metamorfosisBook);
        Media addedMovie = library.addMedia(inceptionMovie);
        Media addedMusic = library.addMedia(imagineMusic);

        // Play the media items using the returned objects.
        // Although they are instances of their specific classes, they are treated as media types, thanks to polymorphism.
        library.playMedia(addedBook);
        library.playMedia(addedMovie);
        library.playMedia(addedMusic);

    }
}
