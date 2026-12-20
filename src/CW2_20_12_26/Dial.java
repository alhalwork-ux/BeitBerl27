package CW2_20_12_26;

public class Dial extends Control {
    private OnDialListener listener;

    public interface OnDialListener {
        void onPress();
        void onRotate(int amount);
    }


    public Dial(String name) {
        super(name);
    }
    public void setOnDialListener(Dial.OnDialListener listener) {
        this.listener = listener;
    }

    @Override
    public void press() {
        if (listener != null) {
            listener.onPress();
        }
    }
    public void rotate(int amount) {
        if (listener != null) {
            listener.onRotate(amount);
        }
    }
}
