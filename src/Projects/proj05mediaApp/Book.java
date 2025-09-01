package Projects.proj05mediaApp;

public class Book extends Media{
    int pageCount;

    public Book(String title, String creator, int pageCount) {
        super(title, creator);
        this.pageCount = pageCount;
    }

    @Override
    public void play() {
        System.out.printf("Reading %s by %s with %d pages.\n", title, creator, pageCount);
    }
}
