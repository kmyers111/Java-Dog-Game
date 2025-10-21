/*package MainClass;
import javax.swing.*; 
import java.util.ArrayList; 
import java.util.List; 

public class enemyRooms {

	private List<enemyCar> enemies; // Stores all enemies in the room 
	 
    public enemyRooms(JFrame frame, int screenWidth, int screenHeight) { 
        enemies = new ArrayList<>(); 
        generateEnemies(screenWidth, screenHeight, frame); 
    } 
 
    // Generate enemies dynamically 
    private void generateEnemies(int screenWidth, int screenHeight, JFrame frame) { 
        int enemyCount = (int) (Math.random() * 4) + 2; // 2-5 enemies 
        for (int i = 0; i < enemyCount; i++) { 
            enemyCar enemy = new enemyCar(screenWidth, screenHeight); 
            enemies.add(enemy); 
            frame.add(enemy.getLabel()); // Add enemy images to the frame 
        } 
    } 
 
    // Move enemies toward the player 
    public void updateEnemies(Player player) { 
        for (enemyCar enemy : enemies) { 
            enemy.update(player); 
        } 
    } 
 
    // Check if player collides with any enemies 
    public boolean checkCollisions(Player player) { 
        for (enemyCar enemy : enemies) { 
            if (enemy.checkCollision(player)) { 
                return true; 
            } 
        } 
        return false; 
    } 
} 
*/