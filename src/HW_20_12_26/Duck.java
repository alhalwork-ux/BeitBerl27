package HW_20_12_26;

public class Duck extends Bird implements Swimmable,Flyable{
    public Duck(String name, int weightKg, int wingspanCm) {
        super(name, weightKg, wingspanCm);
    }

    @Override
    public void swim() {
        System.out.println(getName() + " is on the water");
    }

    @Override
    public void fly() {
        System.out.println(getName() + " flies low (" + getWingspanCm() + " cm)");
    }
}
