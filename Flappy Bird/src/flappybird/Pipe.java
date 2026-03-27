package flappybird;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.geom.AffineTransform;

// Inheritance: Pipe extends GameObject
public class Pipe extends GameObject implements Renderable {

    // Encapsulation: private field
    private PipeFacing facing;
    private Image pipeHead, pipeLength;

    public static final int PIPE_W = 50, PIPE_H = 30;

    public Pipe(int x, int y, int height, PipeFacing facing) {
        super(x, y, PIPE_W, height);
        this.facing = facing;
        try {
            pipeHead = ImageIO.read(new File("D:\\68160166\\Flappy Bird\\78px-Pipe.png"));
            pipeLength = ImageIO.read(new File("D:\\68160166\\Flappy Bird\\pipe_part.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Overriding: override update() จาก GameObject
    @Override
    public void update() {
        x -= 3;  // เลื่อนท่อไปทางซ้าย
    }

    // Overriding: implements render() จาก Renderable
    @Override
    public void render(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        AffineTransform old = g2d.getTransform();
        g2d.translate(x + PIPE_W / 2.0, y + PIPE_H / 2.0);
        if (facing == PipeFacing.DOWN) {
            g2d.translate(0, height);
            g2d.rotate(Math.PI);
        }
        g2d.drawImage(pipeHead, -PIPE_W / 2, -PIPE_H / 2, PIPE_W, PIPE_H, null);
        g2d.drawImage(pipeLength, -PIPE_W / 2, PIPE_H / 2, PIPE_W, height, null);
        g2d.setTransform(old);
    }

    public boolean isOffScreen() {
        return x + width <= 0;
    }

    public PipeFacing getFacing() { return facing; }
}
