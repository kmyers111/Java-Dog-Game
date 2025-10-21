package MainClass;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

public class carNPCRun {
	
	static ImageIcon redCar = new ImageIcon("resources/redCar.png");
	static ImageIcon blueCar = new ImageIcon("resources/blueCar.png");
	static Rectangle carHitbox;

	static ImageIcon greenCar = new ImageIcon("resources/greenCar.png");
	static ImageIcon purpleCar = new ImageIcon("resources/purpleCar.png");
	static ImageIcon scar = new ImageIcon("resources/scarCar.png");

	
	//this method creates a blue car and handles movement and player interaction 
	public static void bluePlace(JFrame frame, JPanel panel, JLabel label1) {
		//frame.getContentPane().removeAll();
		
		carNPCMake blue = new carNPCMake(frame, "", blueCar, label1, 1000, 200, (ActionListener) new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				frame.repaint();
			}
			
	});
		JButton newCar = blue.getButton();
	     for(int i = 0; i < 100; i+= 10) {
	    	 Timer timer = new Timer(100, new ActionListener() {
	    		 int x = 1000;
	    		 
				@Override
				public void actionPerformed(ActionEvent e) {
					carHitbox = newCar.getBounds();
					newCar.setBounds(x - 100, 200, 200, 150);
			    	 x -=  20;
			    	Rectangle hitbox = label1.getBounds();
			 		
			 		if(hitbox.intersects(carHitbox)) {
			 			label1.setLocation(100, 90);
			 			frame.repaint();
			 		}
			 		
			    	 if(newCar.getX() == 200) {
			    		 //int x = bx
			    		 //int y = by;
			    		 frame.remove(newCar);
			    		 frame.repaint();
			    		 System.out.println("boundary reached");
						
						}
			    	 //frame.repaint();
					
				}
				
	    	 });
	    	 timer.start();
	    	 
	    	 frame.repaint();
	    	 System.out.println("hi " + i);
	     };
		JButton blueCar = blue.getButton();
		blueCar.setLocation(1000, 200);
		frame.setLayout(null);
    	frame.add(blueCar);
    	// Make the frame visible
    	frame.setVisible(true);
    	
 		
	}


	public static void greenPlace(JFrame frame, JPanel panel, JLabel label1) {
		//frame.getContentPane().removeAll();
		
		carNPCMake green = new carNPCMake(frame, "", greenCar, label1, 160, 500, (ActionListener) new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				frame.repaint();
			}
			
	});
		JButton newCar = green.getButton();
	     for(int i = 0; i < 100; i+= 10) {
	    	 Timer timer = new Timer(100, new ActionListener() {
	    		 int x = 300;
	    		 
				@Override
				public void actionPerformed(ActionEvent e) {
					carHitbox = newCar.getBounds();
					newCar.setBounds(x - 100, 400, 200, 150);
			    	 x +=  20;
			    	Rectangle hitbox = label1.getBounds();
			 		
			 		if(hitbox.intersects(carHitbox)) {
			 			label1.setLocation(1000, 90);
			 			frame.repaint();
			 		}
			 		
			    	 if(newCar.getX() == 1100) {
			    		 //int x = bx
			    		 //int y = by; 
			    		 frame.remove(newCar);
			    		 frame.repaint();
			    		 System.out.println("boundary reached");
						
						}
			    	 //frame.repaint();
					
				}
				
	    	 });
	    	 timer.start();
	    	 
	    	 frame.repaint();
	    	 System.out.println("hi " + i);
	     };
		JButton greenCar = green.getButton();
		greenCar.setLocation(160, 400);
		frame.setLayout(null);
    	frame.add(greenCar);
    	// Make the frame visible
    	frame.setVisible(true);
    	
 		
	}
public static void purplePlace(JFrame frame, JPanel panel, JLabel label1) {
		
		carNPCMake purple = new carNPCMake(frame, "", purpleCar, label1, 160, 400, (ActionListener) new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				frame.repaint();
			}
			
	});
		JButton newCar = purple.getButton();
	     for(int i = 0; i < 100; i+= 10) {
	    	 Timer timer = new Timer(100, new ActionListener() {
	    		 int x = 0;
	    		 
				@Override
				public void actionPerformed(ActionEvent e) {
					carHitbox = newCar.getBounds();
					newCar.setBounds(x - 100, 400, 200, 150);
			    	 x +=  20;
			    	Rectangle hitbox = label1.getBounds();
			 		
			 		if(hitbox.intersects(carHitbox)) {
			 			label1.setLocation(1000, 90);
			 			frame.repaint();
			 		}
			 		
			    	 if(newCar.getX() == 1100) {
			    		 frame.remove(newCar);
			    		 frame.repaint();
			    		 System.out.println("boundary reached");
						
						}
			    	 
			    	 if(newCar.getX() < 160) {
			    		 newCar.setVisible(false);
			    	 } else {
			    		 newCar.setVisible(true);
			    	 }
				}
				
	    	 });
	    	 timer.start();
	    	 
	    	 frame.repaint();
	    	 System.out.println("hi " + i);
	     };
		JButton purpleCar = purple.getButton();
		purpleCar.setLocation(0, 400);
		frame.setLayout(null);
    	frame.add(purpleCar);
    	frame.setVisible(true);
    	
 		
	}
	//this method creates a red car and handles movement and player interaction

	

	public static void redPlace(JFrame frame, JPanel panel, JLabel label1) {
		//frame.getContentPane().removeAll();
		
		carNPCMake red = new carNPCMake(frame, "", redCar, label1, 1000, 200, (ActionListener) new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				frame.repaint();
			}
			
	});
		JButton newCar = red.getButton();
	     for(int i = 0; i < 100; i+= 10) {
	    	 Timer timer = new Timer(100, new ActionListener() {
	    		 int x = 1000;
	    		 
				@Override
				public void actionPerformed(ActionEvent e) {
					carHitbox = newCar.getBounds();
					newCar.setBounds(x - 100, 200, 200, 150);
			    	 x -=  20;
			    	Rectangle hitbox = label1.getBounds();
			 		
			 		if(hitbox.intersects(carHitbox)) {
			 			label1.setLocation(1000, 90);
			 			frame.repaint();
			 		}
			 		
			    	 if(newCar.getX() == 200) {
			    		 frame.remove(newCar);
			    		 frame.repaint();
			    		 System.out.println("boundary reached");
						
						}
				}
				
	    	 });
	    	 timer.start();
	    	 
	    	 frame.repaint();
	    	 System.out.println("hi " + i);
	     };
		JButton redCar = red.getButton();
		redCar.setLocation(1000, 200);
		frame.setLayout(null);
    	frame.add(redCar);
    	// Make the frame visible
    	frame.setVisible(true);
    	
 		
	}
	
public static void scarPlace(JFrame frame, JPanel panel, JLabel label1) {
		
		carNPCMake aj = new carNPCMake(frame, "", scar, label1, 1000, 200, (ActionListener) new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				frame.repaint();
			}
			
	});
		JButton newCar = aj.getButton();
	     for(int i = 0; i < 100; i+= 10) {
	    	 Timer timer = new Timer(100, new ActionListener() {
	    		 int x = 1300;
	    		 
				@Override
				public void actionPerformed(ActionEvent e) {
					carHitbox = newCar.getBounds();
					newCar.setBounds(x - 100, 200, 50, 200);
			    	 x -=  20;
			    	Rectangle hitbox = label1.getBounds();
			 		
			 		if(hitbox.intersects(carHitbox)) {
			 			label1.setLocation(1000, 90);
			 			frame.repaint();
			 		}
			 		
			    	 if(newCar.getX() == 200) {
			    		 frame.remove(newCar);
			    		 frame.repaint();
			    		 System.out.println("boundary reached");
						
						}
			    	 if(newCar.getX() > 1100) {
			    		 newCar.setVisible(false);
			    	 } else {
			    		 newCar.setVisible(true);
			    	 }
				}
				
	    	 });
	    	 timer.start();
	    	 
	    	 frame.repaint();
	    	 System.out.println("hi " + i);
	     };
		JButton scarCar = aj.getButton();
		scarCar.setLocation(1300, 200);
		frame.setLayout(null);
    	frame.add(scarCar);
    	frame.setVisible(true);
    	
 		
	}
	

	
}
