// Parent class for Song. Contains shared media info and demonstrates inheritance.

public abstract class Media {
  private String title;
  private int duration;

  // Media Class Constructor
  public Media(String title, int duration){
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

  
