package Workshop;
class Lamp {
    boolean isOn;

    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON: " + isOn);
    }

    void turnOff() {
        isOn = false;
        System.out.println("Lamp is ON: " + isOn);
    }

    public static void main(String[] args) {
        Lamp lamp1 = new Lamp();

        lamp1.turnOn();   
        lamp1.turnOff(); 
    }
}