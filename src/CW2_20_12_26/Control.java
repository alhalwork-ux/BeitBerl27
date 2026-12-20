package CW2_20_12_26;

public abstract class Control {
    private String name;

    public Control(String name){
        this.name = name;
    }

    public String getName() { return this.name; }
    public abstract void press();
}
