package HW_20_12_26;

public abstract class Bird extends Animal {
    private int wingspanCm; // размах крыльев в см

    public Bird(String name, int weight, int wingspanCm){
        super(name,weight);
        this.wingspanCm = wingspanCm;
    }

    public int getWingspanCm() { return this.wingspanCm; }

    @Override
    public int dailyFoodGrams(){
        return getWeightKg() * 100;
    }
}
