package CW2_20_12_26;

public class DeliveryRobot extends Robot{
    private int capacity;
    private int totalPackages;

    public DeliveryRobot(String name, int capacity){
        super(name);
        this.capacity = capacity;
        this.totalPackages = 0;
    }

    @Override
    public void work(int amount){
        if (!canWork(amount))
            return;
        if (amount > capacity) {
            System.out.println(getName() + " capacity exceeded");
        } else {
            totalPackages += amount;
            System.out.println(getName() + " delivered " + amount + " package(s)");
        }
    }

    @Override
    public int getCompletedTasks() {
        return totalPackages;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + totalPackages + " packages");
    }
}
