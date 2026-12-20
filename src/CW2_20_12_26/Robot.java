package CW2_20_12_26;

public abstract class Robot {
    private String name;
    private boolean active;

    public Robot(String name){
        this.name = name;
        this.active = false;
    }

    public String getName() { return name; }
    public boolean isActive() { return active; }

    public void togglePower() {
        this.active = !this.active;
        System.out.println(this.name + (active ? " ON" : " OFF"));
    }

    // protected - доступен самому Robot и его наследникам, но не остальному код
    protected boolean canWork(int amount){
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return false;
        }
        if (!active) {
            System.out.println(name + " is OFF");
            return false;
        }
        return true;
    }

    public abstract void work(int amount);

    public abstract int getCompletedTasks();

    public abstract void printStatus();
}
