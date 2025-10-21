/*
package MainClass;

import java.awt.*;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import java.awt.Rectangle;


	public class Player { 
	    private int x, y; 
	    private int speedX, speedY; 
	    private JLabel playerLabel; 
	 
	    public Player(int startX, int startY) { 
	        this.x = startX; 
	        this.y = startY; 
	        this.speedX = 0; 
	        this.speedY = 0; 
	 
	        // Load player sprite 
	        ImageIcon icon = new ImageIcon("resources/dirtyBigSpriteRight.png"); 
	        playerLabel = new JLabel(icon); 
	        playerLabel.setBounds(x, y, 200, 250); 
	    } 
	 
	    public void update() { 
	        x += speedX; 
	        y += speedY; 
	        if (x < 0) x = 0; 
	        if (x > 768) x = 768; 
	        if (y < 0) y = 0; 
	        if (y > 568) y = 568; 
	 
	        playerLabel.setLocation(x, y); 
	    } 
	 
	    public void setSpeed(int dx, int dy) { 
	        this.speedX = dx; 
	        this.speedY = dy; 
	    } 
	 
	    public JLabel getLabel() { 
	        return playerLabel; 
	    } 
	 
	    public int getX() { return x; } 
	    public int getY() { return y; } 
	} 
*/