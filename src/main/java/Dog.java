import zero.Color;
import zero.GameApp;
import zero.SpriteAnimation;

/** An ordinary object: coordinates change only when update is called. */
public class Dog {
    private final SpriteAnimation animation;
    private double x;
    private double y;
    private double size = 24;
    private final double speed = 180;

    public Dog(double startX, double startY, SpriteAnimation animation) {
        x = startX;
        y = startY;
        this.animation = animation;
    }

    public void update(int horizontal, int vertical, double seconds,
                       double canvasWidth, double canvasHeight) {
        x += horizontal * speed * seconds;
        x = Math.max(0, Math.min(x, (canvasWidth - 24) / 1.3));
        size = 24 + x * 0.6;
        y = (canvasHeight - size) / 2;
        if (horizontal != 0) {
            animation.update(seconds);
        }
    }

    public double getMouthX() {
        return x + size;
    }

    public void draw(GameApp app) {
        app.image(animation, x, y, size, size);
    }
}