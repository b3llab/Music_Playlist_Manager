// Create the Song class with title, artist, and duration

public class Song extends Media{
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
  
} // end Class Song
