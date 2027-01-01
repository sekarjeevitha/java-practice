class Phone {
    String brand = "Nokia";
    void makeCall() {
        System.out.println("Making call..");
    }
}
class SmartPhone extends Phone {
    void useCamera() {
        System.out.println("Using camera");
    }
}
public class A2 {
    public static void main(String[] args) {

        SmartPhone myPhone = new SmartPhone();
        System.out.println("Brand: " + myPhone.brand);
        System.out.println("-------------");
        myPhone.makeCall();
        myPhone.useCamera();
        
    }
    
}
