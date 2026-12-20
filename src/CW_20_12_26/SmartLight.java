package CW_20_12_26;

public class SmartLight implements Clickable{
    private boolean on = false;

    @Override
    public void onClick(){
        on = !on;
        System.out.println(on ? "Light is on" : "Light is off");
    }

    public void connect(Button button){
        button.setListener(this);
    }
}