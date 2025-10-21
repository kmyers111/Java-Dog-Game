/*package MainClass;
import java.awt.*;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
public class enemyCar { 
    private int x, y; // Enemy position 
    private int speed; // Enemy speed 
    private JLabel enemyLabel; // Enemy image 
    private Random random; // Randomizer for movement 
 
    public enemyCar(int screenWidth, int screenHeight) { 
        this.random = new Random(); 
 
        // Randomly spawn enemy within screen bounds 
        this.x = random.nextInt(screenWidth - 12); 
        this.y = random.nextInt(screenHeight / 2); 
        this.speed = random.nextInt(1) + 1; // Speed between 2 and 3 
 
        // Load enemy sprite 
 
        ImageIcon icon = new ImageIcon("resources/blueCar.png" ); 
        enemyLabel = new JLabel(icon); 
        enemyLabel.setBounds(x, y, 200, 250); // Set enemy's position 
    } 
 
    // Update enemy movement towards the player 
    public void update(Player player) { 
        if (player.getX() > this.x) x += speed; 
        else if (player.getX() < this.x) x -= speed; 
 
        if (player.getY() > this.y) y += speed; 
        else if (player.getY() < this.y) y -= speed; 
 
        // Keep enemy within screen bounds 
        if (x < 0) x = 0; 
        if (x > 1500) x = 1500; 
        if (y < 0) y = 0; 
        if (y > 1500) y = 1500; 
 
        enemyLabel.setLocation(x, y); // Update enemy position on screen 
    } 
 
    // Check if the enemy collides with the player 
    public boolean checkCollision(Player player) { 
        return enemyLabel.getBounds().intersects(player.getLabel().getBounds()); 
    } 
 
    // Get enemy image label to add to the game frame 
    public JLabel getLabel() { 
        return enemyLabel; 
    } 
} 
*/
