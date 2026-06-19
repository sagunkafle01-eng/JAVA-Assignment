package week4;

abstract class SmartDevice {

    String brand;
    String model;

    SmartDevice(String b, String m) {
        brand = b;
        model = m;
    }

    abstract void turnOn();

    abstract void turnOff();
}

class SmartPhone extends SmartDevice {

    SmartPhone(String b, String m) {
        super(b, m);
    }

    void turnOn() {
        System.out.println(brand + " " + model + " phone is starting");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " phone is shutting down");
    }
}

class SmartWatch extends SmartDevice {

    SmartWatch(String b, String m) {
        super(b, m);
    }

    void turnOn() {
        System.out.println(brand + " " + model + " watch is starting");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " watch is shutting down");
    }
}

public class SmartDevices {

    public static void main(String[] args) {

        SmartDevice sp1 = new SmartPhone("Samsung", "A55");
        SmartDevice sp2 = new SmartPhone("Redmi", "Note 13");

        SmartDevice sw1 = new SmartWatch("Noise", "Fit Pro");
        SmartDevice sw2 = new SmartWatch("Boat", "Wave Neo");

        SmartDevice devices[] = {sp1, sp2, sw1, sw2};

        System.out.println("Devices Turning On");

        for (SmartDevice d : devices) {
            d.turnOn();
        }

        System.out.println();

        System.out.println("Devices Turning Off");

        for (SmartDevice d : devices) {
            d.turnOff();
        }
    }
}