package CW2_20_12_26;

public class Main {
    public static void main(String[] args) {
        /*Robot carrier = new DeliveryRobot("Carrier", 3);
        carrier.work(2);
        carrier.togglePower();
        carrier.work(2);
        carrier.work(4);
        carrier.work(-1);
        carrier.printStatus();

        Robot cleaner = new CleaningRobot("Cleaner", 10);
        cleaner.togglePower();
        cleaner.work(6);
        cleaner.work(5);
        cleaner.printStatus(); */

        Button b = new Button("Power");
        b.press();

        b.setOnPressListener(() -> System.out.println("First"));
        b.press();

        b.setOnPressListener(() -> System.out.println("Second"));
        b.press();

        Dial d = new Dial("Work");
        d.setOnDialListener(new Dial.OnDialListener() {
            @Override
            public void onPress() {
                System.out.println("Dial pressed");
            }
            @Override
            public void onRotate(int amount) {
                System.out.println("Dial rotated by " + amount);
            }
        });
        d.press();
        d.rotate(3);
    }
}
