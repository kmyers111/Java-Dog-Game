package MainClass;


import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

import javax.swing.*;

public class Rooms{
	
//these are the needed images and variable to run the rest of the program
	static ImageIcon icon = new ImageIcon("resources/dirtyBigSprite.png");
	static ImageIcon icon2 = new ImageIcon("resources/dirtyBigSpriteRight.png");
	static ImageIcon icon3 = new ImageIcon("resources/dirtyBigSpriteWalkLeft.png");
	static ImageIcon icon4 = new ImageIcon("resources/downDirty.png");
	static ImageIcon swim1 = new ImageIcon("resources/dirtySR.png");
	static JLabel label1 = new JLabel();
	static ImageIcon arrow = new ImageIcon("resources/arrow.png");

	static String currentRoom = "emptyRoom";
	public static ArrayList<Rectangle> roomBoundariesArray = new ArrayList<>(); //array to store
																	//specialized boundaries per room


	public Rooms(JFrame frame, String bgPath, int i, int j) {
		// TODO Auto-generated constructor stub
	}

//this method handles all of the rooms transitions and player movement occurring in the game frame
	
	public static void Sprite(JFrame frame1){		
		
		JLabel label1 = new JLabel(); //this is the player character

//this is the outer boundaries found in border rooms to ensure players cannot leave the panel room
		Rectangle upper = new Rectangle(120, 30, 1000, 5);
		Rectangle lower = new Rectangle(120, 820, 1000, 5);
		Rectangle left = new Rectangle(210, 25, 5, 800);
		Rectangle right = new Rectangle(1240, 25, 5, 800);	
		
//this key listener handles player movement and recognizes boundaries		
		frame1.addKeyListener(new KeyListener() {
			@Override
			public void keyTyped(KeyEvent e) {
				//gives a character output when a key is pressed
				
				
			}

			@Override
			public void keyPressed(KeyEvent e) {
				int newX = label1.getX();
				int newY = label1.getY();
				Rectangle hitbox = label1.getBounds(); //player hitbox

				System.out.println(e.getKeyCode());
				//new int locationX = label1.getX();
				//when a key is pressed, an int is returned (uses keycode)
				switch(e.getKeyCode()) { 
					case 40: label1.setLocation(label1.getX(), label1.getY() + 10);
					//this handles downward player movement
						if(hitbox.intersects(lower)) { 
							//this checks if the player is hitting the lower boundary
				        	label1.setLocation(newX, newY);
				        	frame1.repaint();
					    	}
						hitbox = label1.getBounds(); 
				//this checks if the player is hitting any specialized boundaries
						if(currentRoom.equals("roomEight") || currentRoom.equals("roomSix") ||
								currentRoom.equals("roomFive") || currentRoom.equals("roomFour")||
								currentRoom.equals("roomThree")) {
							for (Rectangle boundary : roomBoundariesArray) {
		//this retrieves the specialized boundaries in the array and checks if they have been hit
					    	    if (hitbox.intersects(boundary)) {
					    	        System.out.println("Collision detected");
					    	        label1.setLocation(newX, newY);
					    	    }
					    	}
						}
						break;
					case 38: label1.setLocation(label1.getX(), label1.getY() - 10); //upward player movement
						if(hitbox.intersects(upper)) {
							//this checks if the player hits the upper room boundary
				        	label1.setLocation(newX, newY);
				        	frame1.repaint();
				    	}
						hitbox = label1.getBounds();
					//this checks if the player hits specialized boundaries
						if(currentRoom.equals("roomEight") || currentRoom.equals("roomSix") ||
								currentRoom.equals("roomFive") || currentRoom.equals("roomFour")||
								currentRoom.equals("roomThree")) {
							for (Rectangle boundary : roomBoundariesArray) {
					    	    if (hitbox.intersects(boundary)) {
					    	        System.out.println("Collision detected");
					    	        label1.setLocation(newX, newY);
					    	    }
					    	}
						}
						break;
					case 37: label1.setLocation(label1.getX() - 10, label1.getY()); //left player movement
						if(hitbox.intersects(left)) {
							//this checks if the player hits left player movement
				        	label1.setLocation(newX, newY);
				        	frame1.repaint();
				    	}
						hitbox = label1.getBounds(); 
					//this checks if the player hits any specialized boundaries while moving left
						if(currentRoom.equals("roomEight") || currentRoom.equals("roomSix") ||
								currentRoom.equals("roomFive") || currentRoom.equals("roomFour")||
								currentRoom.equals("roomThree")) {
							for (Rectangle boundary : roomBoundariesArray) {
					    	    if (hitbox.intersects(boundary)) {
					    	        System.out.println("Collision detected");
					    	        label1.setLocation(newX, newY);
					    	    }
					    	}
						}
					label1.setIcon(icon); //this changes the character image to suit the direction of movement
					break;
					case 39: label1.setLocation(label1.getX() + 10, label1.getY()); //right movement
						label1.setIcon(icon2); //resets the player image to face right
						if(hitbox.intersects(right)) {
							//checks if the player intersects the right boundary and prevents movement
				        	label1.setLocation(newX, newY);
				        	frame1.repaint();
				    	}
						hitbox = label1.getBounds(); 
						//checks if the player hits a specialized boundary
						if(currentRoom.equals("roomEight") || currentRoom.equals("roomSix") ||
								currentRoom.equals("roomFive") || currentRoom.equals("roomFour") ||
								currentRoom.equals("roomThree")) {
							for (Rectangle boundary : roomBoundariesArray) {
					    	    if (hitbox.intersects(boundary)) {
					    	        System.out.println("Collision detected");
					    	        label1.setLocation(newX, newY);
					    	    }
					    	}
						}
							break;					
				}

	//this section of code detects which location the player is at and changing the room panel
				//depending on the direction the player is going
				if (label1.getX() == 210) { //for rooms when the player is going left
					if (currentRoom.equals("roomOne")) {
						currentRoom = "emptyRoom"; //sets currentRoom to handle proper room transitions
						int locationY = label1.getY(); //gets player location
						roomCreation room = new roomCreation(frame1, "resources/spawn.png", label1); //creates room panel 
						label1.setLocation(1130, locationY); //sets player location
						JPanel panel = room.getPanel(); //gets the panel to be added to the frame
						frame1.add(panel); //adds room panel to frame

					}else if(currentRoom.equals("roomTwo")) { //checks what room the player is currently in
						currentRoom = "roomOne";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/lake1.png", label1);
						label1.setLocation(1130, locationY);
						JPanel panel = room.getPanel();
						npcRun.deliPlace(frame1, panel); //adds npc charlotte
						frame1.add(panel);
					}else if(currentRoom.equals("roomFour")) {
						currentRoom = "roomFive";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/room5.png", label1);
						label1.setLocation(1130, locationY);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel); //calls a method to add room boundaries for the current room
					    carNPCRun.redPlace(frame1, panel, label1); //adds car obstacle
					    carNPCRun.scarPlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomFive")) {
						currentRoom = "roomThree";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/road3.png", label1);
						label1.setLocation(1130, locationY);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.greenPlace(frame1, panel, label1);
					    carNPCRun.purplePlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomEight")) {
						currentRoom = "roomSeven";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/room8.png", label1);
						label1.setLocation(1130, locationY);
						JPanel panel = room.getPanel();
						npcRun.stanleyPlace(frame1, panel);
						frame1.add(panel);
					}else if(currentRoom.equals("roomSeven")) {
						currentRoom = "roomSix";
						int locationY = label1.getY();
						int locationX = label1.getX();
						roomCreation room = new roomCreation(frame1, "resources/room7.png", label1);
						label1.setLocation(1130, locationY);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
						marketButtons.market(frame1, panel, label1, locationX);
						npcRun.jackPlace(frame1, panel);
						frame1.add(panel);
					}
					
				} else if (label1.getX() == 1140) { //for rooms when the player is going right
					if (currentRoom.equals("emptyRoom")) {
						
						currentRoom = "roomOne";
						
						int locationY = label1.getY();
						roomCreation room = new roomCreation( frame1, "resources/lake1.png", label1);
						JPanel panel = room.getPanel();
						npcRun.deliPlace(frame1, panel);
						label1.setLocation(220, locationY);
						
						frame1.add(panel);

					}else if(currentRoom.equals("roomOne")) {
						currentRoom = "roomTwo";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/lake2.png", label1);
						label1.setLocation(220, locationY);
						JPanel panel = room.getPanel();
						npcRun.buffyPlace(frame1, panel);
						frame1.add(panel);
					}else if(currentRoom.equals("roomThree")) {
						currentRoom = "roomFive";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/room5.png", label1);
						label1.setLocation(220, locationY);
						
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.redPlace(frame1, panel, label1);
					    carNPCRun.scarPlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomFive")) {
						currentRoom = "roomFour";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/roadOne.png", label1);
						label1.setLocation(220, locationY);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.bluePlace(frame1, panel, label1);
					    carNPCRun.greenPlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomSix")) {
						currentRoom = "roomSeven";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/room8.png", label1);
						label1.setLocation(220, locationY);
						JPanel panel = room.getPanel();
						npcRun.stanleyPlace(frame1, panel);
						frame1.add(panel);
					}else if(currentRoom.equals("roomSeven")) {
						currentRoom = "roomEight";
						int locationY = label1.getY();
						roomCreation room = new roomCreation(frame1, "resources/room9.png", label1);
						label1.setLocation(220, locationY);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
						npcRun.ajPlace(frame1, panel);
						npcRun.grafisPlace(frame1, panel, label1);
						frame1.add(panel);
					}
					
				}else if (label1.getY() == 750) { //for rooms when the player is going down
					if(currentRoom.equals("emptyRoom")) { 
						currentRoom = "roomThree";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/road3.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.greenPlace(frame1, panel, label1);
					    carNPCRun.purplePlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomOne")){
						currentRoom = "roomFive";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/room5.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.redPlace(frame1, panel, label1);
					    carNPCRun.scarPlace(frame1, panel, label1);
						frame1.add(panel);

					}else if(currentRoom.equals("roomTwo")) {
						currentRoom = "roomFour";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/roadOne.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.bluePlace(frame1, panel, label1);
					    carNPCRun.greenPlace(frame1, panel, label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomThree")) {
						currentRoom = "roomSix";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/room7.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
						npcRun.jackPlace(frame1, panel);
												
						marketButtons.market(frame1, panel, label1, locationX); //adds the enter buttons for the market
						frame1.add(panel);
					}else if(currentRoom.equals("roomFive")) {
						currentRoom = "roomSeven";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/room8.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
						npcRun.stanleyPlace(frame1, panel);
						frame1.add(panel);
					}else if(currentRoom.equals("roomFour")) {
						currentRoom = "roomEight";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/room9.png", label1);
						label1.setBounds(locationX, 40, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    npcRun.grafisPlace(frame1, panel, label1); //adds npc with combat
						npcRun.ajPlace(frame1, panel);
						frame1.add(panel);
					}
				} else if (label1.getY() == 30) { //for rooms when the player is going up
					if(currentRoom.equals("roomThree")) {
						currentRoom = "emptyRoom";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/spawn.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
						//panel.add(label1);
						frame1.add(panel);
					}else if(currentRoom.equals("roomFour")) {
						currentRoom = "roomTwo";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/lake2.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
						npcRun.buffyPlace(frame1, panel);
						frame1.add(panel);
					}else if(currentRoom.equals("roomFive")) {
						currentRoom = "roomOne";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/lake1.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
						npcRun.deliPlace(frame1, panel); //adds npc Charlotte
						frame1.add(panel);						
					}else if(currentRoom.equals("roomSix")) {
						currentRoom = "roomThree";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/road3.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.greenPlace(frame1, panel, label1);
					    carNPCRun.purplePlace(frame1, panel, label1);
						frame1.add(panel);						
					}else if(currentRoom.equals("roomSeven")) {
						currentRoom = "roomFive";
						int locationX = label1.getX();
						roomCreation room = new roomCreation( frame1, "resources/room5.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.redPlace(frame1, panel, label1);
					    carNPCRun.scarPlace(frame1, panel, label1);
						frame1.add(panel);						
					}else if(currentRoom.equals("roomEight")) {
						currentRoom = "roomFour";
						int locationX = label1.getX();
						roomCreation room = new roomCreation(frame1, "resources/roadOne.png", label1);
						label1.setBounds(locationX, 740, 105, 72);
						JPanel panel = room.getPanel();
					    roomBoundaries(currentRoom, panel);
					    carNPCRun.bluePlace(frame1, panel, label1);
					    carNPCRun.greenPlace(frame1, panel, label1);
						frame1.add(panel);						
					}
				}
			}
			@Override
			public void keyReleased(KeyEvent e) {
			}
		});
		
	//this sets the initial data for the player label character
		label1.setBounds(400, 200, 105, 72);
		label1.setIcon(icon);
		label1.setOpaque(false);
		frame1.add(label1);

	//this creates the first room the player spawns in 
		roomCreation room = new roomCreation(frame1, "resources/spawn.png", label1);
		JPanel panel = room.getPanel();
		panel.setLayout(null);
		
		frame1.add(panel);
		new mapButton(frame1, panel, label1, 100, label1.getX(), label1.getY()); //creates the map button
		
		
		frame1.setVisible(true);
		
		}
	
	//this method creates the specialized room boundaries depending on a certain room
	
	public static void roomBoundaries(String currentRoom, JPanel panel) {
		if(currentRoom.equals("roomSix")) { //boundaries for market room
			roomBoundariesArray.clear();
			
			roomBoundariesArray.add(new Rectangle(38, 200, 520, 190)); //upper building

			roomBoundariesArray.add(new Rectangle(840, 516, 382, 270)); //lower building


			
		} else if (currentRoom.equals("roomEight")) { //boundaries for neighborhood room
			roomBoundariesArray.clear();

			
			roomBoundariesArray.add(new Rectangle(570, 230, 240, 500)); //left fence
		
			roomBoundariesArray.add(new Rectangle(950, 230, 200, 300)); //right fence
			
		}else if (currentRoom.equals("roomFour")) { //lower boundary for right road 
			roomBoundariesArray.clear();

			roomBoundariesArray.add(new Rectangle(0, 590, 1800, 5));

		}else if (currentRoom.equals("roomFive")) { // boundary for middle road
			roomBoundariesArray.clear();
			roomBoundariesArray.add(new Rectangle(0, 590, 1800, 5));
			//roomBoundariesArray.add(new Rectangle(0, 250, 1800, 5));

		}else if (currentRoom.equals("roomThree")) { // upper boundary for left road
			roomBoundariesArray.clear();
			//roomBoundariesArray.add(new Rectangle(0, 250, 1800, 5));
			
		}else {
			roomBoundariesArray.clear();

		}
	}
}


