/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package flappybird;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;

// Association: GamePanel "มี" Bird, PipePair, ScoreManager
public class GamePanel extends JPanel {

    // Encapsulation: private fields
    private Bird bird;
    private ArrayList<PipePair> pipes;
    private ScoreManager scoreManager;
    private FlappyBird fb;

    private Font scoreFont, pauseFont;
    public static final Color BG = new Color(0, 158, 158);

    public GamePanel(FlappyBird fb, Bird bird,
                     ArrayList<PipePair> pipes, ScoreManager score) {
        this.fb = fb;
        this.bird = bird;
        this.pipes = pipes;
        this.scoreManager = score;
        scoreFont = new Font("Comic Sans MS", Font.BOLD, 18);
        pauseFont = new Font("Arial", Font.BOLD, 48);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(BG);
        g.fillRect(0, 0, FlappyBird.WIDTH, FlappyBird.HEIGHT);

        // Polymorphism: เรียก render() ผ่าน Renderable reference
        // ทั้ง bird.render() และ pipe.render() เรียกแบบเดียวกัน
        // แต่ให้ผลต่างกัน (นก vs ท่อ)
        bird.render(g);

        for (PipePair pair : pipes) {
            pair.render(g);
        }

        g.setFont(scoreFont);
        g.setColor(Color.BLACK);
        g.drawString("Score: " + scoreManager.getScore(), 10, 20);
        g.drawString("Best: " + scoreManager.getHighScore(), 10, 40);

        if (fb.isPaused()) {
            g.setFont(pauseFont);
            g.setColor(new Color(0, 0, 0, 170));
            g.drawString("PAUSED", FlappyBird.WIDTH / 2 - 100, FlappyBird.HEIGHT / 2 - 100);
            g.drawString("PRESS SPACE TO BEGIN",
                    FlappyBird.WIDTH / 2 - 300, FlappyBird.HEIGHT / 2 + 50);
        }
    }
}
