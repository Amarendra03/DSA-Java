package OOPS;

public class Superkey {
    static void main() {
        horse h =new horse();
        System.out.println();

    }
}
class Animal{
    String color="brown";
    Animal(){
        System.out.println("animal  constructor is called");
    }
}
class horse extends Animal{
    horse() {
        super.color="brown";
        System.out.println("horse constructor is called");
    }
}
