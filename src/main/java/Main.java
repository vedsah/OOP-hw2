public class Main {
    public static void attemptToChangePrimitive(int val) {
        System.out.println("Inside method, parameter 'val' starts as: " + val);
        val = 99; // Local change
        System.out.println("Inside method, parameter 'val' is now: " + val);
    }

    // Used for Exercise 5
    public static int sumCoordinates(Point... points) {
        // Implementation needed for Exercise 5
        int total = 0;
        for (int j = 0; j < points.length; j++) {
            total += points[j].x;
        }
        return total;
    }

    public static void main(String[] args) {
        // --- Implement all exercises here ---
        System.out.println("Hello World!");
        //exercise 1, declaring point object, comparing value before and after applying move method
        Point startPoint;
        startPoint= new Point(10,20);
        System.out.println(startPoint.x);
        startPoint.move(5,-3);
        startPoint.printState();

        //Exercise 2, observing java's pass by value
        int orignalValue = 50;
        attemptToChangePrimitive(orignalValue);
        System.out.println(orignalValue);
        //output will remain unchanged because for primitives java sends only value of the variable
        //This means the method receives a copy of the value and is unable to change the orignal variable.

        //Checking the no argument constuctor results in a point (0,0)
        Point refpoint2 = new Point();
        refpoint2.printState();

        //Exercise 5 passing a sequence of points into sumCoordinates and checking the output
        int sumSequence = sumCoordinates(new Point(0,1), new Point(1,1), new Point(8,3));
        System.out.println("Sum sequence is " + sumSequence);

        //Passing an array into sumCOordinates and checking the output
        Point[] points = {new Point(0,1), new Point(1,1), new Point(8,3)};
        int sumArray= sumCoordinates(points);
        System.out.println("Sum array is " + sumArray);

        //Exercise 7 instantiating device and microwave obbjects
        Device d1 = new Device(10);
        Microwave m1 = new Microwave(10,20);

        //upCasting polyDevice to Microwave and checking that it was sucessfull
        Device polyDevice;
        polyDevice= m1;
        polyDevice.printDescription();
        // the output prints using the method in Mircowave. This is because although the declared type of polyDevice
        // is Device, at run time its actual type becomes MicroWave.
        // Java sees this an uses its runtime type to use the overridden printDescription.

        //exercise 8 checking that polyDevice is a microwave object so it can be safeley downcast
        if (polyDevice instanceof Microwave){
            Microwave microwave = (Microwave) polyDevice;
            microwave.heatFood();
        }

    }

}
