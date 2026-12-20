package CW2_20_12_26;

public class CleaningRobot extends Robot {
    private int energyPerArea;
    private int battery;
    private int cleanedAreas;

    public CleaningRobot(String name, int energyPerARea){
        super(name);
        this.battery = 100;
        this.energyPerArea = energyPerArea;
        this.cleanedAreas = 0;
    }

    @Override
    public void work(int amount){
        if (!canWork(amount)) {
            return;
        }
        int needed = amount * energyPerArea;
        if (needed > battery) {
            System.out.println(getName() + " not enough battery");
        } else {
            battery -= needed;
            cleanedAreas += amount;
            System.out.println(getName() + " cleaned " + amount + " area(s)");
        }
    }

    @Override
    public int getCompletedTasks() {
        return cleanedAreas;
    }

    @Override
    public void printStatus() {
        System.out.println(getName() + ": " + cleanedAreas + " areas, battery: " + battery);
    }
}
