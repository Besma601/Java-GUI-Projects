import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {

    // Size of each square in the game
    final int SIZE = 25;

    // Number of squares horizontally and vertically
    final int WIDTH = 20;
    final int HEIGHT = 20;

    // Window dimensions
    final int SCREEN_WIDTH = WIDTH * SIZE;
    final int SCREEN_HEIGHT = HEIGHT * SIZE;

    // Arrays to store the snake's body positions
    int[] snakeX = new int[WIDTH * HEIGHT];
    int[] snakeY = new int[WIDTH * HEIGHT];

    // Snake starts with 3 body parts
    int length = 3;

    // Snake movement direction
    char direction = 'R';

    // Food position
    int foodX;
    int foodY;

    // Score
    int score = 0;

    // Game state
    boolean gameOver = false;

    // Timer controls the game loop
    Timer timer;

    // Random object to generate food positions
    Random random = new Random();

    // Constructor
    public SnakeGame() {

        // Set panel size and background
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setBackground(Color.BLACK);

        // Allow the panel to receive keyboard events
        setFocusable(true);
        addKeyListener(this);

        // Initial snake position
        snakeX[0] = 10;
        snakeY[0] = 10;

        snakeX[1] = 9;
        snakeY[1] = 10;

        snakeX[2] = 8;
        snakeY[2] = 10;

        // Generate the first food
        createFood();

        // Start the game loop (150 milliseconds per move)
        timer = new Timer(150, this);
        timer.start();
    }

    // Draw everything on the screen
    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Draw the food
        g.setColor(Color.RED);
        g.fillOval(foodX * SIZE, foodY * SIZE, SIZE, SIZE);

        // Draw the snake
        for (int i = 0; i < length; i++) {

            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(Color.YELLOW);
            }

            g.fillRect(snakeX[i] * SIZE, snakeY[i] * SIZE, SIZE, SIZE);
        }

        // Display score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        // Display game over message
        if (gameOver) {

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 35));

            g.drawString("GAME OVER", 130, 240);

            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press R to restart", 165, 280);
        }
    }

    // Move the snake
    public void move() {

        // Move every body part to the previous part's position
        for (int i = length; i > 0; i--) {

            snakeX[i] = snakeX[i - 1];
            snakeY[i] = snakeY[i - 1];
        }

        // Move the head according to the direction
        switch (direction) {

            case 'U':
                snakeY[0]--;
                break;

            case 'D':
                snakeY[0]++;
                break;

            case 'L':
                snakeX[0]--;
                break;

            case 'R':
                snakeX[0]++;
                break;
        }

        // Check if the snake eats the food
        if (snakeX[0] == foodX && snakeY[0] == foodY) {

            score += 10;
            length++;

            createFood();
        }

        // Check for collisions
        checkCollision();
    }

    // Generate food at a random position
    public void createFood() {

        boolean occupied;

        do {

            occupied = false;

            foodX = random.nextInt(WIDTH);
            foodY = random.nextInt(HEIGHT);

            // Make sure food does not appear inside the snake
            for (int i = 0; i < length; i++) {

                if (foodX == snakeX[i] && foodY == snakeY[i]) {
                    occupied = true;
                    break;
                }
            }

        } while (occupied);
    }

    // Check if the snake hits a wall or itself
    public void checkCollision() {

        // Check wall collision
        if (snakeX[0] < 0 || snakeX[0] >= WIDTH ||
                snakeY[0] < 0 || snakeY[0] >= HEIGHT) {

            gameOver = true;
        }

        // Check collision with the snake's body
        for (int i = 1; i < length; i++) {

            if (snakeX[0] == snakeX[i] &&
                    snakeY[0] == snakeY[i]) {

                gameOver = true;
            }
        }

        // Stop the timer when the game ends
        if (gameOver) {
            timer.stop();
        }
    }

    // Game loop
    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            move();

            // Redraw the screen
            repaint();
        }
    }

    // Keyboard controls
    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        // Restart the game
        if (key == KeyEvent.VK_R && gameOver) {

            restartGame();
            return;
        }

        if (gameOver) {
            return;
        }

        // Change direction without allowing the snake to reverse
        if (key == KeyEvent.VK_UP && direction != 'D') {
            direction = 'U';
        }

        else if (key == KeyEvent.VK_DOWN && direction != 'U') {
            direction = 'D';
        }

        else if (key == KeyEvent.VK_LEFT && direction != 'R') {
            direction = 'L';
        }

        else if (key == KeyEvent.VK_RIGHT && direction != 'L') {
            direction = 'R';
        }
    }

    // Restart the game
    public void restartGame() {

        length = 3;
        score = 0;
        direction = 'R';
        gameOver = false;

        // Restore the initial snake position
        snakeX[0] = 10;
        snakeY[0] = 10;

        snakeX[1] = 9;
        snakeY[1] = 10;

        snakeX[2] = 8;
        snakeY[2] = 10;

        createFood();

        timer.start();
        repaint();
    }

    // Required KeyListener methods
    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // Main method
    public static void main(String[] args) {

        JFrame frame = new JFrame("Snake Game");

        SnakeGame game = new SnakeGame();

        frame.add(game);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);

        // Give keyboard focus to the game panel
        game.requestFocusInWindow();
    }
}
