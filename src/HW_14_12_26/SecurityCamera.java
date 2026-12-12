package HW_14_12_26;

public class SecurityCamera extends Device{
    private boolean nightVision;

    public SecurityCamera(String name){
        super(name);
        this.nightVision = false;
    }

    public void setNightVision(boolean enabled) { this.nightVision = enabled; }

    @Override
    public void operate(){
        System.out.println(getName() + " camera is filming. \nNight vision status: " + this.nightVision);
    }

    @Override
    public String toString(){
        return super.toString() + "\nNight vision: " + this.nightVision;
    }
}
