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


public class mapButton {
	//static ImageIcon mapButton = new ImageIcon("resources/enterButton.png");
	
	static ImageIcon arrowButton = new ImageIcon("resources/arrow.png"); 
	
	static ImageIcon mapButton = new ImageIcon("resources/mapButton.png"); 
	
	JButton buttonMap;
	
	static JLabel labelA;
	
	static JButton viewBillboard;
	
	static JButton backButton;
	
	//This class creates the button that opens the in-game map

public mapButton(JFrame frame, JPanel panel, JLabel label, int location, int labelx, int labely) {
	 buttonMap = buttonCreation(-90, 0, mapButton, panel);
	 
	 labelA = new JLabel("hello");
	
	 panel.add(buttonMap);
	 
	 frame.repaint();
	 
	 buttonMap.addMouseListener(new MouseAdapter() {
   	 @Override
        public void mouseClicked(MouseEvent e) {
   		 	frame.getContentPane().removeAll();
   		 	
   		 	frame.requestFocusInWindow();
   		 	
			roomCreation room = new roomCreation(frame, "resources/map.png", labelA);
			
			JPanel newPanel = room.getPanel();
						
			backButton = backButtonCreate(frame, label, buttonMap, labelx, labely);
						
			frame.add(newPanel);
			

			frame.add(backButton);

			frame.repaint();
			 
        }
   });
	 
	 
	 

}
	public static JButton buttonCreation(int x, int y, ImageIcon ImageIcon, JPanel panel) {
		JButton buttonCreated = new JButton();
	
		buttonCreated.setIcon(ImageIcon);
	 
		buttonCreated.setBorder(BorderFactory.createEmptyBorder());
      
		buttonCreated.setContentAreaFilled(false);
   
		buttonCreated.setOpaque(false);
   
		buttonCreated.setBounds(x, y, 300, 200);

		return buttonCreated;
 
	}
	
	//This is the button to remove the map button

	public static JButton backButtonCreate(JFrame frame, JLabel label, JButton button1, int labelX, int labelY) {
		backButton = new JButton();
		
		backButton.setIcon(arrowButton);
	 
		backButton.setBorder(BorderFactory.createEmptyBorder());
      
		backButton.setContentAreaFilled(false);
   
		backButton.setOpaque(false);
   
		backButton.setBounds(-90, 200, 400, 200);
		
		
	backButton.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		frame.remove(backButton);
		
		roomCreation room = new roomCreation(frame, "resources/spawn.png", label);
		
		JPanel panel = room.getPanel();
		
		
		label.setBounds(labelX, labelY, 105, 72);
		
		
		
		frame.add(panel);
		
		
		panel.add(button1);

        frame.repaint();
   		frame.requestFocus();
			
		}

	});
	return backButton;
	
	}

	
}