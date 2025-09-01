package Projects.proj05mediaApp;

public class Media {
    //common attributes of all media types
    String title, creator;

    public Media(String title, String creator) {
        this.title = title;
        this.creator = creator;
    }

    public void play(){
        System.out.printf("Playing %s by %s\n", title, creator);
    }
}
