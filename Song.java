// Create the Song class with title, artist, and duration

public Class Song extends Media{
  private String artist;

  // Constructor
  public Song (String title, String artist, int duration){
    super(title, duration);
    this.artist = artist;

  // Return artist name
  public String getArtist(){
    return artist;
  }
  
} // end Class Song
