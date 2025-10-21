//Made by Kara
package MainClass;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.sound.sampled.*;
import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class soundsRun {
	
	//all of the different song options
	static String fileOne = "sounds/titletrack.wav";
	static String fileTwo = "sounds/explore.wav";
	static String fileThree = "sounds/nostalgia.wav";
	static String fileLoss = "sounds/road.wav";
	
	static String filePwn = "sounds/pwned.wav";
	
	static String fileBoss = "sounds/bossMusic.wav";
	
	static ImageIcon bOne = new ImageIcon("resources/tOneB.png");
	static ImageIcon bTwo = new ImageIcon("resources/tTwoB.png");
	static ImageIcon bThree = new ImageIcon("resources/tThreeB.png");
	
	static ImageIcon dont = new ImageIcon("resources/easterEgg.png");
	
	
	
//this is just like the npcRun class, except instead of text labels it just runs the music inside of the existing panel
	public static void bOnePlace(JFrame frame, JPanel panel) {
		settingsButtons trackUno = new settingsButtons("", bOne, 250, 400, (ActionListener) new ActionListener() {
	    	    
			@Override
			public void actionPerformed(ActionEvent e) {
				// Stop all music before starting a new track
				stopAllSounds();

				// Play the new track
				try {
    				File musicpath = new File(fileOne);
    				if (musicpath.exists()) {
    					AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath);
    					Clip clip = AudioSystem.getClip();
    					clip.open(audio);
    					clip.loop(Clip.LOOP_CONTINUOUSLY);
    					clip.start();
    					//this adds the song to the "playing" sounds so I can remove it easily
    					MenuA.activeClips.add(clip); 
    					System.out.println("music playing");
    				} else {
    					//this print line is very odd so it's obvious with the other lines which error happened 
    					System.out.println("helpelpmee");
    				}
    			} catch (Exception a) {
    				System.out.println(a);
    			}
			}
		});
		
		frame.setLayout(null);
		frame.add(trackUno.getButton());
		frame.setVisible(true);
	}
	
	//all methods in this class essentially are the exact same thing with different locations and filepaths
	public static void bTwoPlace(JFrame frame, JPanel panel) {
		settingsButtons trackDos = new settingsButtons("", bTwo, 625, 400, (ActionListener) new ActionListener() {
	    	    
			@Override
			public void actionPerformed(ActionEvent e) {
				// Stop all currently playing clips before starting a new one
				stopAllSounds();

				// Play the new track
				try {
    				File musicpath2 = new File(fileTwo);
    				if (musicpath2.exists()) {
    					AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath2);
    					Clip clip = AudioSystem.getClip();
    					clip.open(audio);
    					clip.loop(Clip.LOOP_CONTINUOUSLY);
    					clip.start();
    					MenuA.activeClips.add(clip); 
    					System.out.println("music playing");
    				} else {
    					System.out.println("helpelpmee");
    				}
    			} catch (Exception a) {
    				System.out.println(a);
    			}
			}
		});
		
		frame.setLayout(null);
		frame.add(trackDos.getButton());
		frame.setVisible(true);
	}
	
	public static void bThreePlace(JFrame frame, JPanel panel) {
		settingsButtons trackTres = new settingsButtons("", bThree, 1000, 400, (ActionListener) new ActionListener() {
	    	    
			@Override
			public void actionPerformed(ActionEvent e) {
				// Stop all currently playing clips before starting a new one
				stopAllSounds();

				// Play the new track
				try {
    				File musicpath3 = new File(fileThree);
    				if (musicpath3.exists()) {
    					AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath3);
    					Clip clip = AudioSystem.getClip();
    					clip.open(audio);
    					clip.loop(Clip.LOOP_CONTINUOUSLY);
    					clip.start();
    					MenuA.activeClips.add(clip); 
    					System.out.println("music playing");
    				} else {
    					System.out.println("helpelpmee");
    				}
    			} catch (Exception a) {
    				System.out.println(a);
    			}
			}
		});
		
		frame.setLayout(null);
		frame.add(trackTres.getButton());
		frame.setVisible(true);
	}
	
	//this has a different icon and also when it is pressed, it opens a new room 
	public static void bPwnedPlace(JFrame frame, JPanel panel, JLabel label) {
		settingsButtons trackPwn = new settingsButtons("", dont, 650, 190, (ActionListener) new ActionListener() {
	    	    
			@Override
			public void actionPerformed(ActionEvent e) {
				// Stop all sounds method
				stopAllSounds();
				
				//this runs the new room, placing the player back at the spawn point
				Rooms.currentRoom = "emptyRoom";
				roomCreation room = new roomCreation(frame, "resources/spawn.png", label);
				label.setLocation(400, 200);
				JPanel panel = room.getPanel();
			
				frame.add(panel);

		        frame.repaint();
		   		frame.requestFocus();

				// Play the new track
				try {
    				File musicpath4 = new File(filePwn);
    				if (musicpath4.exists()) {
    					AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath4);
    					Clip clip = AudioSystem.getClip();
    					clip.open(audio);
    					clip.loop(Clip.LOOP_CONTINUOUSLY);
    					clip.start();
    					MenuA.activeClips.add(clip); 
    					System.out.println("music playing");
    				} else {
    					System.out.println("helpelpmee");
    				}
    			} catch (Exception a) {
    				System.out.println(a);
    			}
			}
		});
		
		frame.setLayout(null);
		frame.add(trackPwn.getButton());
		frame.setVisible(true);
	}
	
	//this method plays the music when the npc pawfia is pressed 
	public static void playBoss() {
		try {
			File musicpath4 = new File(fileBoss);
			if (musicpath4.exists()) {
				AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath4);
				Clip clip = AudioSystem.getClip();
				clip.open(audio);
				clip.loop(Clip.LOOP_CONTINUOUSLY);
				clip.start();
				MenuA.activeClips.add(clip); 
				System.out.println("music playing");
			} else {
				System.out.println("helpelpmee");
			}
		} catch (Exception a) {
			System.out.println(a);
		}
	}
	
	//this is the titletrack played only when the last room is completed and the player is placed into the neighborhood
	public static void playWin() {
		try {
			File musicpath4 = new File(fileOne);
			if (musicpath4.exists()) {
				AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath4);
				Clip clip = AudioSystem.getClip();
				clip.open(audio);
				clip.loop(Clip.LOOP_CONTINUOUSLY);
				clip.start();
				MenuA.activeClips.add(clip); // Add to the list of active clips
				System.out.println("music playing");
			} else {
				System.out.println("helpelpmee");
			}
		} catch (Exception a) {
			System.out.println(a);
		}
	}
	
	//this is a stressful track played when the player has to restart the entire game
	public static void playLoss() {
		try {
			File musicpath4 = new File(fileLoss);
			if (musicpath4.exists()) {
				AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath4);
				Clip clip = AudioSystem.getClip();
				clip.open(audio);
				clip.loop(Clip.LOOP_CONTINUOUSLY);
				clip.start();
				MenuA.activeClips.add(clip); // Add to the list of active clips
				System.out.println("music playing");
			} else {
				System.out.println("helpelpmee");
			}
		} catch (Exception a) {
			System.out.println(a);
		}
	}
	
	
	// Method to stop all currently playing clips
	public static void stopAllSounds() {
		for (Clip clip : MenuA.activeClips) {
			
			//this stops the music or sounds playing
			clip.stop();  
			clip.close(); 
		}
		//this clears the array so that it doesn't get confused later on
		MenuA.activeClips.clear(); 
	}

}