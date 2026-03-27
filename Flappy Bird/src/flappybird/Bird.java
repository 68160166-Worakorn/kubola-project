/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package flappybird;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;

// Inheritance: Bird extends GameObject
// Implements: Renderable (ผ่าน GameObject) และ Resettable
public class Bird extends GameObject implements Resettable {

    // Encapsulation: private fields
    private float vx, vy;
    private Image img;

    public static final int RAD = 25;

    public Bird() {
        super(FlappyBird.WIDTH / 2f, FlappyBird.HEIGHT / 2f, RAD * 2, RAD * 2);
        this.vx = 0;
        this.vy = 0;
        try {
            img = ImageIO.read(new File("D:\\68160166\\Flappy Bird\\sticker,375x360.u2.png"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Overriding: override abstract update() จาก GameObject
    @Override
    public void update() {
        x += vx;
        y += vy;
        vy += 0.5f;  // gravity
    }

    // Overriding: implements render() จาก Renderable (ผ่าน GameObject)
    @Override
    public void render(Graphics g) {
        g.drawImage(img, Math.round(x - RAD), Math.round(y - RAD), RAD * 2, RAD * 2, null);
    }

    // Implements Resettable interface
    @Override
    public void reset() {
        x = FlappyBird.WIDTH / 2f;
        y = FlappyBird.HEIGHT / 2f;
        vx = 0;
        vy = 0;
    }

    public void jump() {
        vy = -8;
    }

    // Getter (Encapsulation)
    public float getVy() { return vy; }
}
