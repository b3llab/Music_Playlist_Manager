# Music Playlist Manager
### Team Names
Bella Burks, Quanterian Hill

### Project Description

### How to Compile and Run

### Data Structure Justification

### Team Reflection
#### Bella Burks
We chose a doubly linked list because navigating the playlist, adding/removing songs, and shuffling songs is easier since elements don't have to be shifted. For the Media and Song classes, I used inheritance. Song inherits the properties title and duration from the parent class Media while also having its own property, artist. A technical problem I encountered was making sure that each class was properly integrated so everything would work properly. I solved this issue by ensuring all method names were the same and variables were consistent. If I were to extend this project into a larger application, I would add a HashMap because it would take an average lookup time of O(1) to search for a song rather than searching the entire doubly linked list.
#### Quanterian Hill
We chose a doubly linked list because a playlist needs to move both forward and backward, and the extra prev pointer gives O(1) movement in both directions without shifting elements. For my part, I also built a stack to power the undo feature, since undo is last-in, first-out and push and pop are both O(1). I used inheritance and polymorphism by creating an abstract EditAction class with AddAction, RemoveAction, and ShuffleAction subclasses, so Playlist can call undo() on any action without knowing its type. A technical problem I encountered was keeping the now-playing pointer correct when the current song was removed or shuffled. I solved this by routing every edit through internal methods that update the pointer, so an undo doesn’t record itself in the history. If I were to extend this project into a larger application, I would add a HashMap because it would take an average lookup time of O(1) to search for a song rather than scanning the whole list.

#### Member 3

#### Member 4

#### Member 5
