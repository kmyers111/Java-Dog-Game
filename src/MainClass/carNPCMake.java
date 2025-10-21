package MainClass;

import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;

public class carNPCMake{
	
	//This class creates a car GUI piece that will be used in the carNPCRun
	
	static ImageIcon redCar = new ImageIcon("resources/redCar.png");
	static JButton car;
	
	public carNPCMake(JFrame frame, String label, ImageIcon ImageIcon, JLabel label1, int bx, int by, ActionListener actionListener) {
		car = new JButton(label);
		
		 car.setIcon(ImageIcon);
		 
		 car.setBorder(BorderFactory.createEmptyBorder());
	        
	     car.setContentAreaFilled(false);
	     
	     car.setOpaque(false);
	     
	     
	     car.setBounds(bx, by, 200, 150);
	     
	     car.addActionListener(actionListener);
	     

			
	}
	
	public JButton getButton() {
		return car;
	}
}

