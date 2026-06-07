package Workshop;
abstract class Vehicle {
    abstract void wheel();

    abstract void door();
}

class Bus extends Vehicle {
    @Override
    void wheel() {
    }

    void door() {
        System.out.println("Door!");
    }
}

public class Main {
    public static void main(String[] args) {
        Bus bus = new Bus();
        bus.door();
    }
}