package week3;

class Lamp {
    boolean isOn;

    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON");
    }

    void turnOff() {
        isOn = false;
        System.out.println("Lamp is OFF");
    }
}

public class qno6 {
    public static void main(String[] args) {
        Lamp lamp = new Lamp();
        lamp.turnOn();
        lamp.turnOff();
    }
}
