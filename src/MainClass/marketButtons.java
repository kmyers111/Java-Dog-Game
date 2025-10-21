
//made by Kailani

package MainClass;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;


public class marketButtons extends Rooms{
	public marketButtons(JFrame frame, String bgPath, int i, int j) {
		super(frame, bgPath, i, j);
		// TODO Auto-generated constructor stub
	}

	//these are the images and buttons needed to create the buttons for the market
	
	static ImageIcon enterButton = new ImageIcon("resources/enterButton.png");
	
	static ImageIcon arrowButton = new ImageIcon("resources/arrow.png"); 
	
	static ImageIcon viewButton = new ImageIcon("resources/viewButton.png"); 
	
	static JButton button1;
	
	static JButton button2;
	
	static JButton viewBillboard;
	
	static JButton backButton;
	
//this method creates and adds the market buttons to the panel
public static void market(JFrame frame, JPanel panel, JLabel label, int location) {
	 button1 = buttonCreation(-90, 0, enterButton, panel);
	 button2 = buttonCreation(-90, 350, enterButton, panel);
	 
	JLabel labelA = new JLabel("hi");

	 panel.add(button2);
	 panel.add(button1);
	 
	 frame.repaint();
	//this creates the actions for the button that opens up the room with the billboard 
	 button1.addMouseListener(new MouseAdapter() {
   	 @Override
        public void mouseClicked(MouseEvent e) {
   		 	currentRoom = "missingRoom";
   		 	frame.getContentPane().removeAll();
   		 	
   		 	frame.requestFocusInWindow();
   		 	
			roomCreation room = new roomCreation(frame, "resources/missingRoom.png", label);
			
			JPanel newPanel = room.getPanel();
		    roomBoundaries(currentRoom, panel);
			label.setBounds(location, 740, 105, 72);
			
			backButton = backButtonCreate(frame, location, label, button1, button2);
			
			viewBillboard = billboardButton(frame, location, label, button1, button2, labelA); //UNFINISHED
			
			frame.add(newPanel);
			
			frame.add(viewBillboard); //UNFINISHED

			frame.add(backButton);

			frame.repaint();
			 
        }
   });

	 //this creates the set of actions for the button that opens up the easter egg room
	 button2.addMouseListener(new MouseAdapter() {
	   	 @Override
	        public void mouseClicked(MouseEvent e) {
	   		 	currentRoom = "skirtRoom";
	   		 	
	   		 	frame.getContentPane().removeAll();
	   		 	
	   		 	frame.requestFocusInWindow();
	   		 	
				roomCreation room = new roomCreation(frame, "resources/skirtRoom.png", label);
				
				JPanel newPanel = room.getPanel();
			    roomBoundaries(currentRoom, panel);
				label.setBounds(location, 740, 105, 72);
				
				soundsRun.bPwnedPlace(frame, panel, label);
				
				backButton = backButtonCreate(frame, location, label, button1, button2);
				
				frame.add(newPanel);
				
				frame.add(backButton);
				
				frame.repaint();
				 
	        }
	   });
	 

}
//this method can be used to create buttons as needed
	public static JButton buttonCreation(int x, int y, ImageIcon ImageIcon, JPanel panel) {
		JButton buttonCreated = new JButton();
	
		buttonCreated.setIcon(ImageIcon);
	 
		buttonCreated.setBorder(BorderFactory.createEmptyBorder());
      
		buttonCreated.setContentAreaFilled(false);
   
		buttonCreated.setOpaque(false);
   
		buttonCreated.setBounds(x, y, 300, 200);

		return buttonCreated;
 
	}
//this method creates the back button
	public static JButton backButtonCreate(JFrame frame, int locationX, JLabel label, JButton button1, JButton button2) {
		backButton = new JButton();
		
		backButton.setIcon(arrowButton);
	 
		backButton.setBorder(BorderFactory.createEmptyBorder());
      
		backButton.setContentAreaFilled(false);
   
		backButton.setOpaque(false);
   
		backButton.setBounds(-90, 200, 300, 200);
		
	//this creates the actions of when the player hits the back button to return to the outside	
	backButton.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
   		 currentRoom = "roomSix";
		button1.setIcon(enterButton);

		frame.remove(backButton);
		
		roomCreation room = new roomCreation(frame, "resources/room7.png", label);
		
		JPanel panel = room.getPanel();
		npcRun.jackPlace(frame, panel);
		
		label.setBounds(locationX, 40, 105, 72);
		
		frame.add(panel);
		Rooms.roomBoundaries(currentRoom, panel);

		panel.add(button2);
		panel.add(button1);

        frame.repaint();
   		frame.requestFocus();
			
		}

	});
	return backButton;
	
	}
	
	//This method creates the button that allows the user to open the billboard in the market room
	public static JButton billboardButton(JFrame frame, int location, JLabel label, JButton button1, JButton button2, JLabel labelA) {
		viewBillboard = new JButton();
		
		viewBillboard.setIcon(viewButton);
	 
		viewBillboard.setBorder(BorderFactory.createEmptyBorder());
      
		viewBillboard.setContentAreaFilled(false);
   
		viewBillboard.setOpaque(false);
   
		viewBillboard.setBounds(-90, 500, 300, 200);
		
		viewBillboard.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				frame.getContentPane().removeAll();
				
		   		currentRoom = "roomSix";

	   		 	frame.requestFocusInWindow();
	   		 	
				roomCreation room = new roomCreation(frame, "resources/billboardImage.png", labelA);
				
				JPanel newPanel = room.getPanel();
											
				frame.add(newPanel);
				
				button1.setIcon(arrowButton);
				
				frame.add(button1);
				
				frame.repaint();
				
			}

		});
		
		return viewBillboard;
	}
	
}