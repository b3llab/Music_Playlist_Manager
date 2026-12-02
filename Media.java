/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill, Nyah Chambers
* Course: Data Structures
* Date: December 2, 2026
*/

/**
  * A class that represents a media in Music Playlist Manager
  * 
  * @author Bella Burks
*/
public abstract class Media {
  private String title;
  private int duration;

/**
  * Create a new media with a title and duration.
  *
  * @param title The title of the media.
  * @param duration The duration of the media.
*/
  public Media(String title, int duration){
    this.title = title;
    this.duration = duration;
    }

  /** Return the title */
  public String getTitle(){
    return title;
  }

  /** Return the duration */
  public int getDuration(){
    return duration;
  }
} // end Media class

  
