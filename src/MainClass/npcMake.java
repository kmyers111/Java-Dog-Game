//Made  by Kara
package MainClass;

import java.awt.event.ActionListener;

import javax.swing.*;

public class npcMake {
	
	
	
	private static JButton button;
	
	//a constructor that takes in all the different parameters in the different npcs
	public npcMake(String label, ImageIcon ImageIcon, int bx, int by, ActionListener actionListener){
		 button = new JButton(label);
		
		 button.setIcon(ImageIcon);
		 
		 button.setBorder(BorderFactory.createEmptyBorder());
	        
	     button.setContentAreaFilled(false);
	     
	     button.setOpaque(false);
	     
	     button.setBounds(bx, by, 150, 200);
	     
	     button.addActionListener(actionListener);
	     
	}
	
	//a method that returns the button so that it can be placed like a component 
	public JButton getButton() {
		
        return button;
        
    }

}
