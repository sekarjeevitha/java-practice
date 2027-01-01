class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void eat() {
        System.out.println("Animal has eating habit");
    }
}

class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    public void barking() {
        System.out.println("Dog has eating and barking habit");
    }
}

public class A5 {

    public static void main(String[] args) {
        Dog myDog = new Dog("Buddy");

        System.out.println("Name: " + myDog.getName());
        System.out.println("---------------");
        myDog.eat();
        myDog.barking();
    }
}

/*Name: Buddy
---------------
Animal has eating habit
Dog has eating and barking habit */
