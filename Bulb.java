
package bulb;

public class Bulb {
    private boolean state;
    public Bulb() {
        state = false;
    }
    public void on() {
        state = true;
    }
    public void off() {
        state = false;
    }
    public boolean status() {
        return state;
    }
    public String check() {
        boolean on = true;
        String lightOnText = "The lightbulb is currently on. Bright, too.";
        String lightOffText = "The lightbulb is currently off. It's dark!";
        if (status() == on) {
            return lightOnText;
        }
        else {
            return lightOffText;
        }
    }
}
