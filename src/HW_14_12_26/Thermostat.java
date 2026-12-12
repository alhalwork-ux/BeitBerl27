package HW_14_12_26;

public class Thermostat extends Device{

    private int targetTemperature;  // 16-30

    public Thermostat(String name){
        super(name);
        this.targetTemperature = 22;
    }

    public void setTargetTemperature(int value){
        if (value < 16 || value > 30)
            System.out.println("Invalid target temperatue");
        else this.targetTemperature = value;
    }

    // operate in device не вызывается, поэтому не берем super.operate(). так
    // можно только с не абстрактными функциями у родителя
    @Override
    public void operate(){
        System.out.println("Name: "+ getName() + "target temperature: "+this.targetTemperature);
    }

    @Override
    public String toString(){
        return super.toString() + "\nTarget Temperature: " + this.targetTemperature;
    }
}
