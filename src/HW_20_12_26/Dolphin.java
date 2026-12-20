package HW_20_12_26;

public class Dolphin extends Animal{
    public Dolphin(String name, int weight){
        super(name, weight);
    }

    @Override
    public int dailyFoodGrams() {
        return getWeight() * 60;
    }
}
