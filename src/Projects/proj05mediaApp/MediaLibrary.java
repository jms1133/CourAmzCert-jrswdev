package Projects.proj05mediaApp;

public class MediaLibrary {
    Media[] playlist;

    // Method to add media to the library
    public Media addMedia(Media mediaItem){
        System.out.printf("Added %s to the library.\n", mediaItem.title);
        return mediaItem;
    }

    // Method to play the media item
    public void playMedia(Media mediaItem){
        mediaItem.play();   // calls the appropriate play method based on the type of media
    }

    public void addMediaToPlaylist(Media mediaItem){
        // add new item to playlist
    }

    public void playPlaylist(){
        //for loop to play items on the playlist
    }
}
