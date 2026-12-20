package CW_20_12_26;

public class Main {
    public static void main(String[] args) {
        Button b1 = new Button();
        Button b2 = new Button();

        SmartLight light = new SmartLight();
        SmartAlarm alarm = new SmartAlarm();

        light.connect(b1);
        alarm.connect(b2);

        b1.click();
        b2.click();
        b1.click();
        b2.click();
        b2.click();
    }
}
