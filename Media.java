// Parent class for Song. Contains shared media info and demonstrates inheritance.

public class Media {
  private String title;
  private int duration;

  // Song Class Constructor
  public String Media(String title, int duration){
    this.title = title;
    this.duration = duration;
    }

  // Return song title
  public String getTitle(){
    return title;
  }

  // Return song duration
  public int getDuration(){
    return duration;
  }
} // end Media class

  
