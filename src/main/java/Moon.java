import zero.Color;
import zero.GameApp;

public class Moon {

    private double x;
    private double y;
    private double size = 100;
    private boolean visible = true;

    public Moon(double startX, double startY) {
        x = startX;
        y = startY;
    }

    public double getX() {
        return x;
    }

    public void hide() {
        visible = false;
    }

    public void draw(GameApp app) {
        if (visible) {
            app.fill(Color.rgb(255, 225, 130));
            app.circle(x, y, size);
        }
    }
}
