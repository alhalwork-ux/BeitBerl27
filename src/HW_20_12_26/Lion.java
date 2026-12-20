package HW_20_12_26;

public class Lion extends Animal{
    public Lion(String name, int weight){
        super(name, weight);
    }

    @Override
    public int dailyFoodGrams() {
        return getWeightKg() * 50;
    }
}
