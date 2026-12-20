package CW_20_12_26;

public class SmartAlarm implements Clickable{
    private int count = 0;

    @Override
    public void onClick(){
        count++;
        System.out.println("Alarm. count: " + count);
    }

    public void connect(Button button){
        button.setListener(this);
    }
}
