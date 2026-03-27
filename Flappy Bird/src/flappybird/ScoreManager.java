package flappybird;

// Encapsulation: ห่อหุ้มข้อมูล score ไว้ใน class
public class ScoreManager {

    private int score;
    private int highScore;

    public ScoreManager() {
        score = 0;
        highScore = 0;
    }

    // Overloading: เมธอดชื่อเดียวกัน แต่ parameters ต่างกัน
    public void add(int points) {
        score += points;
        if (score > highScore) highScore = score;
    }

    // Overloading: เพิ่ม multiplier เช่น เมื่อได้ combo
    public void add(int points, double multiplier) {
        score += (int)(points * multiplier);
        if (score > highScore) highScore = score;
    }

    public void reset() {
        score = 0;
    }

    // Getters (Encapsulation)
    public int getScore() { return score; }
    public int getHighScore() { return highScore; }
}
