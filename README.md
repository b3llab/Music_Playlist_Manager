# Music Playlist Manager
### Team Names
Bella Burks, Quanterian Hill, Nyah Chambers

### Project Description
The Music Playlist Manager is an application that allows users to create, manage, and navigate their music playlist. Features of the music manager include:
   - adding a song
   - removing a song
   - navigating forward or backward through playlist
   - shuffling the playlist
   - displaying the full playlist

Repository Link: https://github.com/b3llab/Music_Playlist_Manager.git

### How to Compile and Run
#### Compile
Compile all Java files using: javac *.java
#### Run
Run the program using: java Main
   
### Data Structure Justification
For the Music Playlist Manager, a doubly linked list was the main data structure. This is the best choice because it allows insertion, removal, navigation, and shuffling features while maintaining the order of the songs. Each node references the previous and next nodes which allows navigation through the playlist. A doubly linked list does not require all elements to shift when adding or removing songs, unlike ArrayLists.

### Team Reflection
#### Bella Burks
We chose a doubly linked list because navigating the playlist, adding/removing songs, and shuffling songs is easier since elements don't have to be shifted. For the Media and Song classes, I used inheritance. Song inherits the properties title and duration from the parent class Media while also having its own property, artist. For the takeAction() method in the PlaylistMenu class, I utilized helper methods. This helped make the takeAction() method more readable and the overall code look more organized. A technical problem I encountered was making sure that each class was properly integrated so everything would work properly. I solved this issue by ensuring all method names were the same and variables were consistent. If I were to extend this project into a larger application, I would add a HashMap because it would take an average lookup time of O(1) to search for a song rather than searching the entire doubly linked list.
#### Quanterian Hill
We chose a doubly linked list because a playlist needs to move both forward and backward, and the extra prev pointer gives O(1) movement in both directions without shifting elements. For my part, I also built a stack to power the undo feature, since undo is last-in, first-out and push and pop are both O(1). I used inheritance and polymorphism by creating an abstract EditAction class with AddAction, RemoveAction, and ShuffleAction subclasses, so Playlist can call undo() on any action without knowing its type. A technical problem I encountered was keeping the now-playing pointer correct when the current song was removed or shuffled. I solved this by routing every edit through internal methods that update the pointer, so an undo doesn’t record itself in the history. If I were to extend this project into a larger application, I would add a HashMap because it would take an average lookup time of O(1) to search for a song rather than scanning the whole list.
