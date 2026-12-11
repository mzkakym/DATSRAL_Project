# DATSRAL_Project
# Campus Map Finder

A text-only Java program that loads a campus map from a file, lists the
places, and finds the shortest path between two places using
Breadth-First Search (BFS).

## Files

| File                   | Purpose                                        |
|------------------------|------------------------------------------------|
| `CampusMapFinder.java` | Entry point (`main`)                           |
| `Menu.java`            | Text menu and user input                       |
| `MapFileReader.java`   | Reads `campus_map.txt` and builds the graph    |
| `Graph.java`           | Adjacency-list graph and visualization output  |
| `PathFinder.java`      | BFS shortest-path search                       |
| `PlaceStore.java`      | Array list of places, sorting, linear search   |
| `Place.java`           | A single place (name)                          |
| `QueueInterface.java`  | Queue operations (interface)                   |
| `MyQueue.java`         | Circular-array queue used by BFS               |
| `campus_map.txt`       | Map file (must be in the working directory)    |

## How to compile and run

Requirements: JDK 11 or newer.

1. Put all `.java` files and `campus_map.txt` in the same folder.
2. Open a terminal in that folder.
3. Compile:

   ```
   javac *.java
   ```

4. Run:

   ```
   java CampusMapFinder
   ```

The program looks for `campus_map.txt` in the folder it is run from.

## How to run the program from IntelliJ IDE
1. Open your IDE (we currently use IntelliJ)
2. Extract project files and place in a folder
3. Open project in your IDE
2. Go to CampusMapFinder.java
3. Press shift + 10 or click the green arrow

![Running CampusMapFinder in IntelliJ](run.jpg)



## Map file format

Plain text. Each line has two place names separated by a space. Every
line is a road, and roads go both ways.

```
# comment lines and blank lines are ignored
Library Cafeteria
Cafeteria Gym
```

Place names cannot contain spaces (use `Taft-Avenue`, not `Taft Avenue`).
A road cannot connect a place to itself.

## Menu

1. Load the map file.
2. Show all places in A-to-Z order.
3. Find a path between 2 places.
4. Visualize the graph (adjacency list, edge list, layered BFS view).
5. Quit.

Load the map (option 1) before using options 2 to 4.

## Who wrote each part

| Name                    | Part 1                    | Part 2                  |
|-------------------------|---------------------------|-------------------------|
| Tungol, Jude Daniel     | Queue                     | BFS + Campus Map File   |
| Geron, Kyle Benjamin    | Array/list (place storage)| Sorting                 |
| Ricamora, Aethan Kirby  | Graph                     | File Reading + Menu     |

fuwari