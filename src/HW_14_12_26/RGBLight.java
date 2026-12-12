package HW_14_12_26;

public class RGBLight extends SmartLight{
    private String color;

    public RGBLight(String name){
        super(name);
        this.color = "White";
    }

    public RGBLight setColor(String color){
        this.color = color;
        return this;
    }

    @Override
    public void operate(){
        super.operate();
        System.out.println("Color: " + this.color);
    }

    @Override
    public String toString(){
        return super.toString() + "\nColor: " + this.color;
    }

}
