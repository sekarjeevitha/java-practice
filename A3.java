class Phone {

    private String brand;

    public Phone(String brand) {
        this.brand = brand;
    }
    public String getBrand() {
        return brand;
    }
    public void makeCall() {
        System.out.println("Making a call...");
    }
}
class SmartPhone extends Phone {
    public SmartPhone(String brand) {
        super (brand);
    }
    public void useCamera() {
        System.out.println("Using camera");
    }
}


public class A3 {
    public static void main(String[] args) {
        
    }

}
