package MainClass;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class Combat {
	
	//adding all the art to be used later
	static ImageIcon fight = new ImageIcon("resources/fightArena.png");
	static ImageIcon bg = new ImageIcon("resources/arenaBlank.png");
	static ImageIcon arrow = new ImageIcon("resources/arrow.png");
	static ImageIcon attack = new ImageIcon("resources/attackButton.png");
	static ImageIcon again = new ImageIcon("resources/again.png");
	static ImageIcon startOver = new ImageIcon("resources/startOver.png");
	static ImageIcon contin = new ImageIcon("resources/continue.png");
	static ImageIcon begin = new ImageIcon("resources/begin.png");
	static ImageIcon huge = new ImageIcon("resources/hugeDirty.png");
	static ImageIcon theBig = new ImageIcon("resources/bigGrafis.png");
	static ImageIcon introPic = new ImageIcon("resources/intro.png");
	
	
	//class constructor
	public Combat(JFrame frame, JPanel panel, JLabel label) {
		soundsRun.stopAllSounds();
		soundsRun.playBoss();
		
		//making the random number that will be compared to decide the winner
		Random dice = new Random();
		int diceNumber = dice.nextInt(20);
		int grafis = dice.nextInt(20);
		int diceNumber2 = dice.nextInt(20);
		int grafis2 = dice.nextInt(20);
		
		Rooms.currentRoom = "combatRoom";
		
		//images and buttons
		JLabel garf = new JLabel();
		garf.setIcon(theBig);
		garf.setBounds(600, 300, 300, 300);
		garf.setOpaque(true);
		
		JLabel intro = new JLabel();
		intro.setIcon(introPic);
		intro.setBounds(450, 350, 600, 150);
		intro.setOpaque(true);
	
		
		JLabel big = new JLabel();
		big.setIcon(huge);
		big.setBounds(300, 400, 300, 300);
		roomCreation combat = new roomCreation(frame, "resources/arenaBlank.png", intro);
		
		JButton beginButton = new JButton();
		
		beginButton.setBounds(1000, 500, 150, 100);
        beginButton.setIcon(begin);
        beginButton.setContentAreaFilled(false);
        beginButton.setBorder(BorderFactory.createEmptyBorder());
        beginButton.setOpaque(false);
		
		JButton attackButton = new JButton();
		
		attackButton.setBounds(1000, 500, 150, 100);
		attackButton.setIcon(attack);
		attackButton.setContentAreaFilled(false);
		attackButton.setBorder(BorderFactory.createEmptyBorder());
		attackButton.setOpaque(false);
		JPanel panel1 = combat.getPanel();
		
		JButton attackButton2 = new JButton();
		
		attackButton2.setBounds(1000, 500, 150, 100);
		attackButton2.setIcon(attack);
		attackButton2.setContentAreaFilled(false);
		attackButton2.setBorder(BorderFactory.createEmptyBorder());
		attackButton2.setOpaque(false);
		//JPanel panel1 = combat.getPanel();
		
		JButton continueButton = new JButton();
		
		continueButton.setBounds(1000, 500, 150, 100);
		continueButton.setIcon(contin);
		continueButton.setContentAreaFilled(false);
		continueButton.setBorder(BorderFactory.createEmptyBorder());
		continueButton.setOpaque(false);
		
		JButton againButton = new JButton();
		
		againButton.setBounds(1000, 500, 150, 100);
		againButton.setIcon(again);
		againButton.setContentAreaFilled(false);
		againButton.setBorder(BorderFactory.createEmptyBorder());
		againButton.setOpaque(false);
		
		JButton restartButton = new JButton();
		
		restartButton.setBounds(1000, 500, 150, 100);
		restartButton.setIcon(startOver);
		restartButton.setContentAreaFilled(false);
		restartButton.setBorder(BorderFactory.createEmptyBorder());
		restartButton.setOpaque(false);
		
		frame.add(beginButton);
		
		//frame.add(rollButton);
		frame.add(panel1);
		
		beginButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent a) {
				Rooms.currentRoom = "roomEight";
				roomCreation room = new roomCreation(frame, "resources/fightArena.png", big);
				JPanel panel = room.getPanel();
				frame.add(attackButton);
				frame.add(panel);
				frame.repaint();
			}
		});
		
		againButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent a) {
				Rooms.currentRoom = "roomEight";
				roomCreation room = new roomCreation(frame, "resources/fightArena.png", big);
				JPanel panel = room.getPanel();
				frame.add(attackButton2);
				frame.add(panel);
				frame.repaint();
			}
		});
		
		attackButton2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent g) {
				
				frame.remove(attackButton2);
				int youTotal = diceNumber + diceNumber2;
                int grafisTotal = grafis + grafis2;
				//JLabel win = new JLabel("You rolled a " + diceNumber + " and The Pawfia rolled a " + grafis + ": YOU WIN!");
                JLabel win = new JLabel("Your total was " + youTotal + ", and the Pawfia only rolled " + grafisTotal + "\n, YOU WIN!");
                win.setBounds(450, 350, 600, 150);
                win.setBackground(Color.WHITE);
                win.setOpaque(true);
                
                JLabel lose = new JLabel("Your total was only " + youTotal + ", and the Pawfia rolled " + grafisTotal + "\n, You lose.");
                lose.setBounds(450, 350, 600, 150);
                lose.setBackground(Color.WHITE);
                lose.setOpaque(true);
                
                
                System.out.println(youTotal);
                System.out.println(grafisTotal);
                
                if(youTotal > grafisTotal) {
               	 roomCreation room1 = new roomCreation(frame, "resources/arenaBlank.png", win);
               	 JPanel panel = room1.getPanel();
               	 frame.add(continueButton);
               	 frame.add(panel);
               	 frame.repaint();
                } else if (youTotal < grafisTotal) {
               	 roomCreation room2 = new roomCreation( frame, "resources/arenaBlank.png", lose);
               	 JPanel panel = room2.getPanel();
               	 frame.add(restartButton);
               	 frame.add(panel);
               	 frame.repaint();
                } else {
               	 roomCreation room3 = new roomCreation( frame, "resources/arenaBlank.png", lose);
               	 JPanel panel = room3.getPanel();
               	 frame.add(restartButton);
               	 frame.add(panel);
               	 frame.repaint();
                }

                frame.repaint();
       		 frame.requestFocus();
			}
		});
		//if you win
		continueButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent b) {
				soundsRun.stopAllSounds();
				soundsRun.playWin();
				Rooms.currentRoom = "roomEight";
				//int locationX = label.getX();
				roomCreation room = new roomCreation(frame, "resources/room9.png", label);
				label.setBounds(400, 200, 105, 72);
				JPanel panel = room.getPanel();
			    //roomBoundaries(Rooms.currentRoom, panel);
				npcRun.ajPlace(frame, panel);
				frame.add(panel);
			}
		});
		
		//if you lose
		restartButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent b) {
				soundsRun.stopAllSounds();
				soundsRun.playLoss();
				Rooms.currentRoom = "emptyRoom";
				//int locationX = label.getX();
				roomCreation room = new roomCreation(frame, "resources/spawn.png", label);
				label.setBounds(400, 200, 105, 72);
				JPanel panel = room.getPanel();
			    //roomBoundaries(Rooms.currentRoom, panel);
				
				frame.add(panel);
			}
		});
		
		
        attackButton.addMouseListener(new MouseAdapter() {
        	 @Override
             public void mouseClicked(MouseEvent e) {
        		 
                 
                 frame.remove(attackButton);
                 
                 
                 
                 JLabel first = new JLabel("You rolled a " + diceNumber + ", and the Pawfia rolled a " + grafis + ", you can still win!");
                 first.setBounds(450, 350, 600, 150);
                 first.setBackground(Color.WHITE);
                 first.setOpaque(true);
                 
                 roomCreation roomFirst = new roomCreation(frame, "resources/arenaBlank.png", first);
                 JPanel panel = roomFirst.getPanel();
                 frame.add(againButton);
                 frame.add(panel);
                 frame.repaint();
                 
                 /*
                 */
          
             }
        });
		
	}
}
