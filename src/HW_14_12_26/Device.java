package HW_14_12_26;

public abstract class Device {
    private static int nextId = 1000;
    private final int id;
    private String name;
    private boolean poweredOn;

    public Device(String name){
        this.name = name;
        this.id = nextId++;
        this.poweredOn = false;
    }

    public int getId() { return this.id;}
    public String getName() { return this.name; }
    public final boolean isPoweredOn() { return this.poweredOn; }

    // final - запрещает наследникам переопределять метод @Override
    // они не могут заменять логику или дописывать что-либо в функцию
    // иными словами - свет можно включить только через общий пульт, а не отдельно
    public final void turnOn() { this.poweredOn = true; }
    public final void turnOff() { this.poweredOn = false; }

    public abstract void operate();

    // override - берет начало выше по иерархии
    // оверайд в наследнике сразу подвесит несоответствие
    @Override
    public String toString() {
        return String.format("| Device |\nId=%d\nname=%s\nPower status=%b", this.id, this.name, this.poweredOn);
    }
}
