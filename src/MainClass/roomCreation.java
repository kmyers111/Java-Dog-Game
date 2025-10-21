
//made by Kailani

package MainClass;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.util.ArrayList;

//this class handles room creation to be used in the rooms class
public class roomCreation {
	private JPanel panel = new JPanel();
	private Color tan = Color.decode("#D2B48C");

//a constructor that takes in the needed parameters and adds a panel to the frame that suits
//these parameters
	public roomCreation(JFrame frame, String imagePath, JLabel label) {
		frame.getContentPane().removeAll();
		frame.requestFocusInWindow();

		frame.add(label);
		ImageIcon image = new ImageIcon(imagePath);

		JLabel room = new JLabel(image);
		room.setBounds(120,25,1000,800);
		
		panel.setBounds(120, 25, 1280,850);
		panel.setLayout(null);
		panel.setBackground(tan);
		panel.add(room);
		frame.repaint();
		frame.revalidate();
	
	}
	
	//a getter that returns the panel 
	public JPanel getPanel() {
		return panel;
	}
	
}