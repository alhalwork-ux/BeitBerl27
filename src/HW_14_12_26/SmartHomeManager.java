package HW_14_12_26;

public class SmartHomeManager {
    private Device[] generateDevices;

    public SmartHomeManager(){
        generateDevices = new Device[10];
        generateDevices[0] = new SmartLight("Living Room Light").setBrightness(80).setTemperature(4000);
        generateDevices[1] = new SmartLight("Kitchen Light").setBrightness(60).setTemperature(5000);
        generateDevices[2] = new RGBLight("Gaming Room Light").setColor("Blue").setBrightness(90).setTemperature(3500);
        generateDevices[3] = new RGBLight("Gaming Room Light").setColor("Purple").setBrightness(30).setTemperature(2700);

        Thermostat livingAC = new Thermostat("Living Room AC");
        livingAC.setTargetTemperature(24);
        generateDevices[4] = livingAC;

        Thermostat bedroomAC = new Thermostat("Bedroom AC");
        bedroomAC.setTargetTemperature(20);
        generateDevices[5] = bedroomAC;

        SecurityCamera entrancecam = new SecurityCamera("Entrance Camera");
        entrancecam.setNightVision(true);
        generateDevices[6] = entrancecam;

        SecurityCamera gardencam = new SecurityCamera("Garden Camera");
        gardencam.setNightVision(false);
        generateDevices[7] = gardencam;

        SmartLock front = new SmartLock("Front Door");
        front.lock();
        generateDevices[8] = front;

        SmartLock back = new SmartLock("Back Door");
        back.unlock();
        generateDevices[9] = back;
    }

    public void printDevices(Device[] devices){
        if (devices == null) return;

        for (Device d : devices){
            if (d != null)
                System.out.println(d); // d.toString is unnecessary
        }
    }

    public void operateActiveDevices(Device[] devices){
        if (devices == null) return;

        for (Device d : devices){
            if (d != null && d.isPoweredOn())
                d.operate();
        }
    }

    public int countActiveDevices(Device[] devices){
        if(devices == null) return 0;

        int count = 0;
        for(Device d : devices){
            if (d != null && d.isPoweredOn() == true)
                count++;
        }
        return count;
    }

    public void turnOffAllDevices(Device[] devices){
        if (devices == null) return;

        for (Device d : devices){
            if (d != null)
                d.turnOff();
        }
    }

    public void start(){
        Device[] devices = this.generateDevices;

        printDevices(devices);

        int[] toTurnOn = {0, 2, 4, 6, 9};
        for (int idx : toTurnOn) {
            devices[idx].turnOn();
        }

        System.out.println("Active devices: " + countActiveDevices(devices));

        operateActiveDevices(devices);

        devices[2].turnOff();
        System.out.println("Active devices after turning off index 2: " + countActiveDevices(devices));

        turnOffAllDevices(devices);
        System.out.println("Active devices after turning off all: " + countActiveDevices(devices));

        printDevices(devices);
    }
}
