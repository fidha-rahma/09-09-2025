public class Car {
    //property class
    int numDoors;
    boolean isElectric;

    //constuction
    public Car() {
        numDoors = 4;
        isElectric = true;
    }
    public Car(int numDoors, boolean isElectric) {
        this.numDoors = numDoors;
        this.isElectric = isElectric;
    }
    //getter
    //setter
    //method
    public void print(){
        System.out.println("num Doors: " + numDoors);
        System.out.println("is Electric: " + isElectric);
        
    }
}
