abstract class Appliance {

    protected String brand;

    public Appliance(String brand) {
        this.brand = brand;
    }

    public void displayBrand() {
        System.out.println("Brand : " + brand);
    }

    public void turnOn() {
        System.out.println("Power ON");
    }

    public void turnOff() {
        System.out.println("Power OFF");
    }

    public abstract void operate();

    // Template method: the same sequence for every appliance
    public void runCycle() {
        displayBrand();
        turnOn();
        operate();
        turnOff();
    }
}

class WashingMachine extends Appliance {
    public WashingMachine(String brand) { super(brand); }

    @Override
    public void operate() { System.out.println("Washing clothes..."); }
}

class Refrigerator extends Appliance {
    public Refrigerator(String brand) { super(brand); }

    @Override
    public void operate() { System.out.println("Store food & beverages..."); }
}

class Microwave extends Appliance {
    private int seconds;

    public Microwave(String brand, int seconds) {
        super(brand);
        this.seconds = seconds;
    }

    @Override
    public void operate() { System.out.println("Heating food for " + seconds + " seconds..."); }
}

class AirConditioner extends Appliance {
    private int temperature;

    public AirConditioner(String brand, int temperature) {
        super(brand);
        this.temperature = temperature;
    }

    @Override
    public void operate() { System.out.println("Cooling room to " + temperature + " degrees C..."); }
}
