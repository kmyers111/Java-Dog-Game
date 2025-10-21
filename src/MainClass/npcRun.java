//Made by Kara
package MainClass;

import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


public class npcRun {

	//every single image used in this class
	static ImageIcon deli = new ImageIcon("resources/Deli.png");
	static ImageIcon arrow = new ImageIcon("resources/arrow.png");	
	static ImageIcon fight = new ImageIcon("resources/fight.png");	
	static ImageIcon contin = new ImageIcon("resources/continue.png");
	static ImageIcon playAgain = new ImageIcon("resources/playAgain.png");
	
	static ImageIcon textBox = new ImageIcon("resources/charlotteText.png");	
	static ImageIcon textBoxBuffy = new ImageIcon("resources/buffyText.png");	
	static ImageIcon textBoxJack = new ImageIcon("resources/jackText.png");	
	static ImageIcon textBoxStanley = new ImageIcon("resources/stanleyText.png");	
	static ImageIcon textBoxPawfia = new ImageIcon("resources/pawfiaText.png");	
	static ImageIcon textBoxDirty1 = new ImageIcon("resources/dirtyTextOne.png");
	static ImageIcon textBoxDirty2 = new ImageIcon("resources/dirtyTextTwo.png");
	static ImageIcon textBoxDirty3 = new ImageIcon("resources/dirtyTextThree.png");
	static ImageIcon textBoxDirty4 = new ImageIcon("resources/dirtyTextFour.png");
	static ImageIcon textBoxScarlato = new ImageIcon("resources/scarlatoText.png");
	
	static ImageIcon deli1 = new ImageIcon("resources/Deli.png");	
	static ImageIcon buffy1 = new ImageIcon("resources/Buffy.png");	
	static ImageIcon jack1 = new ImageIcon("resources/Jack.png");	
	static ImageIcon stanley1 = new ImageIcon("resources/stanley.png");	
	static ImageIcon aj = new ImageIcon("resources/ajScarlato.png");	
	static ImageIcon win = new ImageIcon("resources/trophy.png");	
	static ImageIcon dont = new ImageIcon("resources/easterEgg.png");	
	static ImageIcon grafis = new ImageIcon("resources/grafis.png");
	static ImageIcon huge1 = new ImageIcon("resources/clean.png");
	
	//sounds
	static String file = "sounds/buttonTap.wav";	
	static String file2 = "sounds/pwned.wav";
	
	static ImageIcon home = new ImageIcon("resources/houseRoom.png");
	
	//each one of the npcPlace methods are pretty much the same, and I could have added more to the npcMake class, but I left this in to learn from it
	public static void deliPlace(JFrame frame, JPanel panel) {
		//this makes the instance of the class
	npcMake deli = new npcMake("", deli1, 400, 450, (ActionListener) new ActionListener() {
		
		//when the npc is clicked, this is what happens
    		@Override
    		public void actionPerformed(ActionEvent e) {
    			//button sound effect
    			settingsButtons.bSound(file);
    			
    			//the right side continue button
    			JButton continueButton = new JButton();
    			continueButton.setBounds(1200, 725, 150, 100);
    			continueButton.setIcon(contin);
    			continueButton.setContentAreaFilled(false);
    			continueButton.setBorder(BorderFactory.createEmptyBorder());
    			continueButton.setOpaque(false);
    		
    			//the arrow button on the left
    			JButton backButton = new JButton();
    			backButton.setBounds(130, 725, 100, 100);
     	        backButton.setIcon(arrow);
     	        backButton.setContentAreaFilled(false);
     	        backButton.setBorder(BorderFactory.createEmptyBorder());
     	        backButton.setOpaque(false);
    			
     	        //the two text boxes
    			JLabel dText1 = new JLabel();
    			dText1.setBounds(240, 670, 1000, 200);
       		 	dText1.setIcon(textBoxDirty1);
       		 	
       		 	JLabel text = new JLabel();
       		 	text.setBounds(240, 670, 1000, 200);
       		 	text.setIcon(textBox);
      
    	        frame.add(panel);
    	        frame.add(continueButton);
    	        frame.add(dText1);
    	        //the continue button removes the first text, adds the second, and switches buttons
    	        continueButton.addMouseListener(new MouseAdapter() {
    				@Override
    				public void mouseClicked(MouseEvent c) {
    					frame.remove(dText1);
    					frame.remove(continueButton);
    					frame.repaint();
    					frame.remove(dText1);
    					frame.remove(continueButton);
    					frame.repaint();
    					
    	    	        frame.add(panel);
    	    	        frame.add(text);
    	    	        frame.add(backButton);
    	    	        frame.repaint();
    					
    				}
    			});
    	        
    	        //the back button removes all the npc dialogue from the frame and gives focus back to the key listener
    	        backButton.addMouseListener(new MouseAdapter() {
    	        	 @Override
    	             public void mouseClicked(MouseEvent e) {
    	        		 
    	        		// Remove the button and text from the frame
    	        		 settingsButtons.bSound(file);
                         frame.remove(backButton);
                         frame.remove(text);

                         frame.repaint();
    	        		 frame.requestFocus();
    	          
    	             }
    	        });
    	        frame.repaint();
    		}
    	});

    	frame.setLayout(null);
    	frame.add(deli.getButton());

    	// Make the frame visible
    	frame.setVisible(true);
		
	}
	
	//this is the same as deliPlace
	public static void buffyPlace(JFrame frame, JPanel panel) {
		npcMake buffy = new npcMake("", buffy1, 950, 250, (ActionListener) new ActionListener() {
			
	    		@Override
	    		public void actionPerformed(ActionEvent e) {
	    			settingsButtons.bSound(file);
	    			
	    			JButton continueButton = new JButton();
	    			continueButton.setBounds(1200, 725, 150, 100);
	    			continueButton.setIcon(contin);
	    			continueButton.setContentAreaFilled(false);
	    			continueButton.setBorder(BorderFactory.createEmptyBorder());
	    			continueButton.setOpaque(false);
	    		
	    			JButton backButton = new JButton();
	    			backButton.setBounds(130, 725, 100, 100);
	     	        backButton.setIcon(arrow);
	     	        backButton.setContentAreaFilled(false);
	     	        backButton.setBorder(BorderFactory.createEmptyBorder());
	     	        backButton.setOpaque(false);
	    			
	    			JLabel dText2 = new JLabel();
	    			dText2.setBounds(240, 670, 1000, 200);
	       		 	dText2.setIcon(textBoxDirty2);
	       		 	
	       		 	JLabel text = new JLabel();
	       		 	text.setBounds(240, 670, 1000, 200);
	       		 	text.setIcon(textBoxBuffy);
	      
	    	        frame.add(panel);
	    	        frame.add(continueButton);
	    	        frame.add(dText2);
	    	        continueButton.addMouseListener(new MouseAdapter() {
	    				@Override
	    				public void mouseClicked(MouseEvent c) {
	    					frame.remove(dText2);
	    					frame.remove(continueButton);
	    					frame.repaint();
	    					
	    	    	        frame.add(panel);
	    	    	        frame.add(text);
	    	    	        frame.add(backButton);
	    	    	        frame.repaint();
	    					
	    				}
	    			});
	    	        
	    	        backButton.addMouseListener(new MouseAdapter() {
	    	        	 @Override
	    	             public void mouseClicked(MouseEvent e) {
	    	        		 
	    	        		// Remove the button and text from the frame
	    	        		 settingsButtons.bSound(file);
	                         frame.remove(backButton);
	                         frame.remove(text);

	                         frame.repaint();
	    	        		 frame.requestFocus();
	    	          
	    	             }
	    	        });
	    	        frame.repaint();
	    		}
	    	});

	    	frame.setLayout(null);
	    	frame.add(buffy.getButton());

	    	// Make the frame visible
	    	frame.setVisible(true);
			
		}
	
	//same as the first two
	public static void jackPlace(JFrame frame, JPanel panel) {
		npcMake jack = new npcMake("", jack1, 1050, 100, (ActionListener) new ActionListener() {
			
	    		@Override
	    		public void actionPerformed(ActionEvent e) {
	    			settingsButtons.bSound(file);
	    			
	    			JButton continueButton = new JButton();
	    			continueButton.setBounds(1200, 725, 150, 100);
	    			continueButton.setIcon(contin);
	    			continueButton.setContentAreaFilled(false);
	    			continueButton.setBorder(BorderFactory.createEmptyBorder());
	    			continueButton.setOpaque(false);
	    		
	    			JButton backButton = new JButton();
	    			backButton.setBounds(130, 725, 100, 100);
	     	        backButton.setIcon(arrow);
	     	        backButton.setContentAreaFilled(false);
	     	        backButton.setBorder(BorderFactory.createEmptyBorder());
	     	        backButton.setOpaque(false);
	    			
	    			JLabel dText3 = new JLabel();
	    			dText3.setBounds(240, 670, 1000, 200);
	       		 	dText3.setIcon(textBoxDirty3);
	       		 	
	       		 	JLabel text = new JLabel();
	       		 	text.setBounds(240, 670, 1000, 200);
	       		 	text.setIcon(textBoxJack);
	      
	    	        frame.add(panel);
	    	        frame.add(continueButton);
	    	        frame.add(text);
	    	        continueButton.addMouseListener(new MouseAdapter() {
	    				@Override
	    				public void mouseClicked(MouseEvent c) {
	    					frame.remove(text);
	    					frame.remove(continueButton);
	    					frame.repaint();
	    					
	    	    	        frame.add(panel);
	    	    	        frame.add(dText3);
	    	    	        frame.add(backButton);
	    	    	        frame.repaint();
	    					
	    				}
	    			});
	    	        
	    	        backButton.addMouseListener(new MouseAdapter() {
	    	        	 @Override
	    	             public void mouseClicked(MouseEvent e) {
	    	        		 
	    	        		// Remove the button and text from the frame
	    	        		 settingsButtons.bSound(file);
	                         frame.remove(backButton);
	                         frame.remove(dText3);

	                         frame.repaint();
	    	        		 frame.requestFocus();
	    	          
	    	             }
	    	        });
	    	        frame.repaint();
	    		}
	    	});

	    	frame.setLayout(null);
	    	frame.add(jack.getButton());

	    	// Make the frame visible
	    	frame.setVisible(true);
			
		}
	
	//this is also the same as the first two 
	public static void stanleyPlace(JFrame frame, JPanel panel) {
		npcMake stanley = new npcMake("", stanley1, 440, 120, (ActionListener) new ActionListener() {
			
	    		@Override
	    		public void actionPerformed(ActionEvent e) {
	    			settingsButtons.bSound(file);
	    			
	    			JButton continueButton = new JButton();
	    			continueButton.setBounds(1200, 725, 150, 100);
	    			continueButton.setIcon(contin);
	    			continueButton.setContentAreaFilled(false);
	    			continueButton.setBorder(BorderFactory.createEmptyBorder());
	    			continueButton.setOpaque(false);
	    		
	    			JButton backButton = new JButton();
	    			backButton.setBounds(130, 725, 100, 100);
	     	        backButton.setIcon(arrow);
	     	        backButton.setContentAreaFilled(false);
	     	        backButton.setBorder(BorderFactory.createEmptyBorder());
	     	        backButton.setOpaque(false);
	    			
	    			JLabel dText4 = new JLabel();
	    			dText4.setBounds(240, 670, 1000, 200);
	       		 	dText4.setIcon(textBoxDirty4);
	       		 	
	       		 	JLabel text = new JLabel();
	       		 	text.setBounds(240, 670, 1000, 200);
	       		 	text.setIcon(textBoxStanley);
	      
	    	        frame.add(panel);
	    	        frame.add(continueButton);
	    	        frame.add(text);
	    	        continueButton.addMouseListener(new MouseAdapter() {
	    				@Override
	    				public void mouseClicked(MouseEvent c) {
	    					frame.remove(text);
	    					frame.remove(continueButton);
	    					frame.repaint();
	    					
	    	    	        frame.add(panel);
	    	    	        frame.add(dText4);
	    	    	        frame.add(backButton);
	    	    	        frame.repaint();
	    					
	    				}
	    			});
	    	        
	    	        backButton.addMouseListener(new MouseAdapter() {
	    	        	 @Override
	    	             public void mouseClicked(MouseEvent e) {
	    	        		 
	    	        		// Remove the button and text from the frame
	    	        		 settingsButtons.bSound(file);
	                         frame.remove(backButton);
	                         frame.remove(dText4);

	                         frame.repaint();
	    	        		 frame.requestFocus();
	    	          
	    	             }
	    	        });
	    	        frame.repaint();
	    		}
	    	});

	    	frame.setLayout(null);
	    	frame.add(stanley.getButton());

	    	// Make the frame visible
	    	frame.setVisible(true);
			
		}
	
	
	//this runs similarly, but when it is pressed, a new room opens up with the play again option button
	public static void ajPlace(JFrame frame, JPanel panel) {
		npcMake scarlato = new npcMake("", aj, 850, 450, (ActionListener) new ActionListener() {
	    	    
	    		@Override
	    		public void actionPerformed(ActionEvent e) {
	    			
	    			JLabel clean = new JLabel();
	    			clean.setIcon(huge1);
	    			clean.setBounds(670, 350, 300, 300);
	    			clean.setOpaque(false);
	    			
	    			settingsButtons.bSound(file);
	    			
	    			JLabel trophy1 = new JLabel();
	    			JButton backButton = new JButton();
	    			
	    			JButton play = new JButton();
	    	        play.setBounds(300, 600, 300, 100);
	    	        play.setIcon(playAgain);
	    	        play.setContentAreaFilled(false);
	    	        play.setBorder(BorderFactory.createEmptyBorder());
	    	        play.setOpaque(false);
	    			
	    	        backButton.setBounds(130, 725, 100, 100);
	    	        backButton.setIcon(arrow);
	    	        backButton.setContentAreaFilled(false);
	    	        backButton.setBorder(BorderFactory.createEmptyBorder());
	    	        backButton.setOpaque(false);
	    	       
	    	        trophy1.setBounds(240, 670, 1000, 200);
	    	        trophy1.setIcon(textBoxScarlato);
	    	        
	    	        frame.add(panel);
	    	       
	                frame.repaint();
	    	       
	    	       
	    	        frame.add(backButton);
	    	        frame.add(trophy1);
	    	        backButton.addMouseListener(new MouseAdapter() {
	    	        	 @Override
	    	             public void mouseClicked(MouseEvent e) {
	    	        		 Rooms.currentRoom = "houseRoom";
	    	        		 settingsButtons.bSound(file);
	    	        		// Remove the button and text from the frame
	    	        		 frame.getContentPane().removeAll();
	    	        		 
	                         frame.remove(backButton);
	                         frame.remove(trophy1);
	                         //new SwingA();
	                         roomCreation room = new roomCreation(frame, "resources/houseRoom.png", clean);
	                         frame.add(play);
	         				 JPanel panel = room.getPanel();
	         				 frame.add(panel);
	         				 
	         				play.addMouseListener(new MouseAdapter() {
	    	                	 @Override
	    	                	 public void mouseClicked(MouseEvent d) {
	    	                		 soundsRun.stopAllSounds();
	    	                		 frame.getContentPane().removeAll();
	    	                		 new SwingA();
	    	                		 //CoolMainClass.main(null);
	    	                		 frame.repaint();
	    	                	 }
	    	                 });
	                         // Revalidate and repaint once after removal
	                         //frame.revalidate();
	                         frame.repaint();
	    	        		 frame.requestFocus();
	    	          
	    	             }
	    	        });
	    			
	    	        frame.repaint();
	    	       
	    		}

	    		
	    	});

	    	frame.setLayout(null);

	    	frame.add(scarlato.getButton());

	    	// Make the frame visible
	    	frame.setVisible(true);
			
		}
	//this is the pawfia
	public static void grafisPlace(JFrame frame, JPanel panel, JLabel label1) {
		npcMake pawfia = new npcMake("", grafis, 800, 90, (ActionListener) new ActionListener() {
	    	    
	    		@Override
	    		public void actionPerformed(ActionEvent e) {
	    			
	    			settingsButtons.bSound(file);
	    			
	    			JLabel text = new JLabel();
	    			JButton fightButton = new JButton();
	    			
	    	        fightButton.setBounds(130, 725, 100, 100);
	    	        fightButton.setIcon(fight);
	    	        fightButton.setContentAreaFilled(false);
	    	        fightButton.setBorder(BorderFactory.createEmptyBorder());
	    	        fightButton.setOpaque(false);
	    	       
	    	        text.setBounds(240, 670, 1000, 200);
	    	        text.setIcon(textBoxPawfia);
	    	        
	    	        frame.add(panel);
	    	       
	                frame.repaint();
	    	       
	    	        frame.add(fightButton);
	    	        frame.add(text);
	    	        fightButton.addMouseListener(new MouseAdapter() {
	    	        	 @Override
	    	             public void mouseClicked(MouseEvent e) {
	    	        		 
	    	        		 settingsButtons.bSound(file);
	    	        		// Remove the button and text from the frame
	                         frame.remove(fightButton);
	                         frame.remove(text);
	                         //combat runs, making a new room in the frame and taking out the neighborhood panel
	                         new Combat(frame, panel, label1);
	                         frame.repaint();
	    	        		 frame.requestFocus();
	    	          
	    	             }
	    	        });
	    			
	    	        frame.repaint();
	    	        
	    		}

	    		
	    	});

	    	frame.setLayout(null);

	    	frame.add(pawfia.getButton());

	    	// Make the frame visible
	    	frame.setVisible(true);
		
		}
	
}
