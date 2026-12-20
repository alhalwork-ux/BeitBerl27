package CW2_20_12_26;

public class Button extends Control{
    private OnPressListener listener;

    // contract
    public interface OnPressListener{
        void onPress();
    }

    public Button(String name) {
        super(name);
    }

    public void setOnPressListener(Button.OnPressListener listener) {
        this.listener = listener;   // podpiska
    }

    @Override
    public void press() {
        if (listener != null) {
            listener.onPress();     // opovesheniye
        }
    }
}
