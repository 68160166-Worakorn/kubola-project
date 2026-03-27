/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package flappybird;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class FlappyBird implements ActionListener, KeyListener {

    public static final int FPS = 60, WIDTH = 640, HEIGHT = 480;

    // Association: FlappyBird "มี" Bird, pipes, ScoreManager, GamePanel
    private Bird bird;
    private JFrame frame;
    private GamePanel panel;
    private ArrayList<PipePair> pipes;
    private ScoreManager scoreManager;

    private int scroll;
    private Timer t;
    private boolean paused;

    public void go() {
        frame = new JFrame("Flappy Bird");
        bird = new Bird();
        pipes = new ArrayList<>();
        scoreManager = new ScoreManager();

        panel = new GamePanel(this, bird, pipes, scoreManager);
        frame.add(panel);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.addKeyListener(this);

        paused = true;
        t = new Timer(1000 / FPS, this);
        t.start();
    }

    public static void main(String[] args) {
        new FlappyBird().go();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        panel.repaint();
        if (!paused) {
            // Polymorphism: bird.update() → เรียกเมธอดที่ override แล้วใน Bird
            bird.update();

            if (scroll % 90 == 0) {
                pipes.add(new PipePair(WIDTH, HEIGHT));
            }

            ArrayList<PipePair> toRemove = new ArrayList<>();
            boolean alive = true;

            for (PipePair pair : pipes) {
                pair.update();  // Polymorphism: update ทุก pipe

                if (pair.isOffScreen()) toRemove.add(pair);

                if (pair.collidesWith(bird)) {
                    alive = false;
                }
            }

            pipes.removeAll(toRemove);

            // Overloading: เรียก add แบบมี multiplier เมื่อ combo
            scoreManager.add(1);

            if (bird.getY() > HEIGHT || bird.getY() + Bird.RAD < 0) {
                alive = false;
            }

            if (!alive) {
                JOptionPane.showMessageDialog(frame,
                        "You lose!\nScore: " + scoreManager.getScore()
                                + "\nBest: " + scoreManager.getHighScore());
                pipes.clear();
                bird.reset();       // Resettable interface
                scoreManager.reset();
                scroll = 0;
                paused = true;
            }

            scroll++;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP) {
            bird.jump();
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            paused = false;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public boolean isPaused() { return paused; }
}
