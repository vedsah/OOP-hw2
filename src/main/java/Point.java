public class Point {
    public int x = 0;
    public int y = 0;

    // Default Constructor (Exercise 3 modification needed here)
    public Point() {
        // Automatically provided if none defined
        this(0); //calls one argument constructor with value 0
    }
    // One-argument constructor
    public Point(int size) {
        // Shadowing resolution used here
        this.x = size; //setting both x and y to same value
        this.y = size;
    }
    // Two-argument constructor
    public Point(int x, int y) {
        // Shadowing resolution used here
        this.x = x;
        this.y = y;
    }

    public void move(int deltaX, int deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public void printState() {
        System.out.println("Point coordinates: (" + x + ", " + y + ")");
    }

}
