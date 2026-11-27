import zero.Key;
import zero.Color;
import zero.GameApp;
import zero.ImageRegion;
import zero.SpriteAnimation;

public class Main extends GameApp {
    private Dog dog;
    private Moon moon;
    private boolean gameOver = false;
    private SpriteAnimation running;

    @Override public void settings() {
        padding(20);
        size(700, 450);
    }

    @Override public void setup() {
        var sheet = loadImage("/dog_run.png");

        ImageRegion[] frames = {
            imageRegion(sheet, 0, 0, 543, 724),
            imageRegion(sheet, 543, 0, 543, 724),
            imageRegion(sheet, 1086, 0, 543, 724),
            imageRegion(sheet, 1629, 0, 543, 724)
        };

        dog = new Dog(20, 180, new SpriteAnimation(8, frames));
        moon = new Moon(590, 225); 
    }

    @Override public void update(double seconds) {
    if (gameOver) {
        if (keyPressed(Key.SPACE)) {
            setup();
            gameOver = false;
        }
        return;
    }
        int horizontal = 0;
        int vertical = 0;
        if (keyDown(Key.LEFT)) horizontal--;
        if (keyDown(Key.RIGHT)) horizontal++;
        dog.update(horizontal, vertical, seconds, width(), height());
        if (dog.getMouthX() >= moon.getX()) {
            moon.hide();
            gameOver = true;
        }
    }

    @Override public void draw() {
        background(Color.rgb(25, 45, 85));
        moon.draw(this);
        dog.draw(this);

        if (gameOver) {
            fill(Color.rgb(255, 225, 130));
            textSize(45);
            text("Lunar Eclipse!", 200, 100);

            textSize(20);
            text("Press SPACE to restart", 240, 380);
        } else {
            fill(Color.rgb(187, 227, 227));
            textSize(20);
            text("Use arrow keys to move.", 20, 30);
        }
    }
    public static void main(String[] args) { launch(args); }
}