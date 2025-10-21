//made by Kara
package MainClass;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.awt.Color;

public class settingsButtons {
	
	
	private static JButton button;
	public static String file = "sounds/buttonTap.wav";
	
	//a constructor class that works exactly like the npcMake class
	public settingsButtons(String label, ImageIcon ImageIcon, int bx, int by, ActionListener actionListener){
		
		 
		
		 button = new JButton(label);
		
		 button.setIcon(ImageIcon);
		 
		 button.setBorder(BorderFactory.createEmptyBorder());
	        
	     button.setContentAreaFilled(false);
	     
	     button.setOpaque(false);
	     
	     button.setBounds(bx, by, 200, 200);
	     
	     button.addActionListener(actionListener);
	     
	}
	
	public JButton getButton() {
		
        return button;
        
    }
	
	//a method that runs the "button clicked" sound
	public static void bSound(String location) {
		// TODO Auto-generated method stub
		
		
		
		try {
			File musicpath = new File(file);
			if (musicpath.exists()) {
				AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath);
				Clip clip = AudioSystem.getClip();
				clip.open(audio);
				
				clip.start();
				//MenuA.activeClips.add(clip);
				System.out.println("music playing");
			} else {
				System.out.println("helpelpmee");
			}
			
		
		
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}
}
