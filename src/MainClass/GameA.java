
//created by Grace

package MainClass;

import javax.swing.JFrame;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class GameA { 

	//this class handles the initial story and starts the main game
	
	static String file = "sounds/buttonTap.wav";
	static ImageIcon start = new ImageIcon("resources/start.png");
	
	public static void gameGUI(JFrame frame) {
		
				
		//adds story panel
		JPanel story = new JPanel();
		story.setBounds(120,25,1280,850);
		story.setBackground(Color.black);
		story.setLayout(null);
		
		//The initial story screen
		
		SwingUtilities.invokeLater(() -> {
			Story storyWindow = new Story(frame, story); // Create Story window

			// story text
			String[] storyLines = {
			"You wake up from a peaceful nap in the fields of Dehli, California...",
			"You can't find your family, and have no idea where to start looking...",
			"Follow the paths to different places around town,",
			"Gather clues from local animals to help navigate the world,",
			"and find your way home to your family, safe and sound.",
			/*
			 * You wake up in an unfamiliar field.. your family's whereabouts are unknown...
			 * 
			 */
			};
			// Display the story with a typewriter effect
			storyWindow.displayStory(storyLines);
			});

		//adds text to story panel (where we will add photo)
		JLabel text1 = new JLabel("Welcome to the story panel");
		text1.setBounds(500, 500, 500, 500);
		
		//button for continue
		JButton continueGame = new JButton();
		continueGame.setIcon(start);
	
		continueGame.setBounds(1000, 600, 200, 100);
		
		//adds text to panel and panel to frame
		story.add(text1);
		story.add(continueGame);
		frame.add(story);
		
		//thing we need 
		frame.setVisible(true);

		//this button that starts the actual game (rooms class)
		continueGame.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			settingsButtons.bSound(file);
			frame.remove(story);
			
			//new playerClass();
			frame.revalidate();
			frame.repaint();
		
			Rooms.Sprite(frame);
		}
	});

	}

}