package HW_20_12_26;

public class Dolphin extends Animal implements Swimmable{
    public Dolphin(String name, int weight){
        super(name, weight);
    }

    @Override
    public int dailyFoodGrams() {
        return getWeightKg() * 60;
    }

    @Override
    public void swim() {
        System.out.println(getName() + " dives underwater");
    }
}
