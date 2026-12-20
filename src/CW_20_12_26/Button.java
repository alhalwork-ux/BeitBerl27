package CW_20_12_26;

public class Button {
    private Clickable listener;

    public void setListener(Clickable listener) {
        this.listener = listener;
    }

    public void click() {
        if (listener != null) {
            listener.onClick();
        }
    }
}
