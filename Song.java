/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

/**
  * Represents a song in Music Playlist Manager.
  * Extends the Media class to inherit title and duration
  * and implements Playable to provide playback features.
  *
  * @author Bella Burks
*/
public class Song extends Media implements Playable{
  private String artist;

/**
  * Create a Song object with a title, duration, artist.
  *
  * @param title The title of the song.
  * @param artist The artist of the song.
  * @param duration The duration of the song.
*/  public Song (String title, String artist, int duration){
    super(title, duration);
    this.artist = artist;
  }

  /** 
    * Returns artist name
    *
    * @return artist's name
  */
  public String getArtist(){
    return artist;
  }

  /** Display song that is playing. */
  @Override
  public void play(){
    System.out.println("Now playing: " + getTitle());
  }

/** Display song that is paused. */
  @Override
  public void pause(){
    System.out.println("Paused: " + getTitle());
  }
  
} // end Class Song
