// Create the Song class with title, artist, and duration

public class Song extends Media implements Playable{
  private String artist;

  // Song Class Constructor
  public Song (String title, String artist, int duration){
    super(title, duration);
    this.artist = artist;
  }

  // Return artist name
  public String getArtist(){
    return artist;
  }

  // Implement Playable interface
  @Override
  public void play(){
    System.out.println("Now playing: " + getTitle());
  }

  @Override
  public void pause(){
    System.out.println("Paused: " + getTitle());
  }
  
} // end Class Song
