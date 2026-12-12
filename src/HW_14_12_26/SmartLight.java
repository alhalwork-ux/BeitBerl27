package HW_14_12_26;

public class SmartLight extends Device{

    private int brightness;     // 0-100
    private int temperature;    // 2700-6500K

    public SmartLight(String name){
        super(name);
        this.brightness = 50;
        this.temperature = 3000;
    }

    /* Возращать this, помогает при написании в мейне
    * вместо -
    * SmartLight lamp = newSmartLight("");
    * lamp.setBrightness(80);
    * lamp.setTemperature(1600);
    * можно-
    * SmartLight lamp = newSmartLight("").setBrightness(80).setTemperature(1600);  */
    // return this; - возращает ту же самую ссылку на обьект
    public SmartLight setBrightness(int value){
        if (value > 100 || value < 0)
            System.out.println("Invalid value!");
        else
            this.brightness = value;
        return this;
    }
    public SmartLight setTemperature(int value){
        if (value > 6500 || value < 2700)
            System.out.println("Invalid value!");
        else
            this.temperature = value;

        return this;
    }

    @Override
    public void operate(){
        System.out.println("Name: " + super.getName() + "\nBrightness: " + this.brightness
                + "\nTemperature:" + this.temperature);
    }

    @Override
    public String toString(){
        return super.toString() + "Name: " + super.getName() + "\nBrightness: " + this.brightness
                + "\nTemperature:" + this.temperature;
    }
}
