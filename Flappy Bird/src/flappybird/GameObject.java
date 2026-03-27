package flappybird;
import java.awt.Graphics;
import java.awt.Rectangle;

// Abstract Class: ไม่สามารถสร้าง object โดยตรง
// บังคับให้ subclass implement update()
public abstract class GameObject implements Renderable {

    // Encapsulation: field เป็น protected เข้าถึงผ่าน subclass
    protected float x, y;
    protected int width, height;

    public GameObject(float x, float y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // Abstract method: Overriding จะเกิดใน subclass
    public abstract void update();

    // Concrete method ที่ subclass ใช้ร่วมกันได้
    public Rectangle getBounds() {
        return new Rectangle((int) x, (int) y, width, height);
    }

    // Getters (Encapsulation)
    public float getX() { return x; }
    public float getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}
