package HW_20_12_26;

public abstract class Animal {
    private String name;
    private int weightKg;

    public Animal(String name, int weight){
        this.name = name;
        this.weightKg = weight;
    }

    public String getName(){ return this.name; }
    public int getWeightKg() { return this.weightKg; }

    public abstract int dailyFoodGrams();

    public void feed(){
        int grams = dailyFoodGrams();
        System.out.println(this.name + " eats " + grams + "g");
    }
}
