public class Microwave extends Device{
    public int maxCookingTime;
    public Microwave(int startPower, int maxCookingTime) {
        super(startPower); //calling device constructor
        this.maxCookingTime = maxCookingTime;
    }

    public void heatFood(){
        System.out.println("Food is heating");
    }

    @Override
    public void printDescription(){
        super.printDescription(); //calling print method from Device
        System.out.println("Max cooking time: " + maxCookingTime);
    }
}
