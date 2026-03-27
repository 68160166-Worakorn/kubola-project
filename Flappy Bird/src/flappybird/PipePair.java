package flappybird;
import java.awt.Graphics;

// Association: PipePair "มี" Pipe 2 ตัว (Composition)
public class PipePair {

    // Encapsulation: private fields
    private Pipe top;
    private Pipe bottom;

    public PipePair(int x, int screenHeight) {
        int topH = (int) ((Math.random() * screenHeight) / 5f + 0.2f * screenHeight);
        int botH = (int) ((Math.random() * screenHeight) / 5f + 0.2f * screenHeight);
        top = new Pipe(x, 0, topH, PipeFacing.DOWN);
        bottom = new Pipe(x, screenHeight - botH, botH, PipeFacing.UP);
    }

    public void update() {
        top.update();
        bottom.update();
    }

    // Polymorphism: เรียก render() ผ่าน reference Renderable
    public void render(Graphics g) {
        top.render(g);
        bottom.render(g);
    }

    public boolean collidesWith(Bird bird) {
        return top.getBounds().contains(bird.getX(), bird.getY())
                || bottom.getBounds().contains(bird.getX(), bird.getY());
    }

    public boolean isOffScreen() {
        return top.isOffScreen();
    }
}
