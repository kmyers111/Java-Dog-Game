//Made by Kara and Kailani
package MainClass;

import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;


public class MenuA {

    //images and filepaths for use later- Kara
    static ImageIcon arrow = new ImageIcon("resources/arrow.png");
    static String filepath = "sounds/titletrack.wav";
    static String file = "sounds/buttonTap.wav";
    
    //an arraylist to keep track of all sounds, so they can be stopped at once- Kara
    public static List<Clip> activeClips = new ArrayList<>();
    
    //a method that plays the titletrack -Kara 
	public static void PlayMusic(String location) {
		
		//the try catch that will print the error if the filepath is wrong- Kara
		try {
			File musicpath = new File(location);
			if (musicpath.exists()) {
				AudioInputStream audio = AudioSystem.getAudioInputStream(musicpath);
				Clip clip = AudioSystem.getClip();
				clip.open(audio);
				clip.loop(clip.LOOP_CONTINUOUSLY);
				clip.start();
				MenuA.activeClips.add(clip);
				System.out.println("music playing");
			} else {
				System.out.println("helpelpmee");
			}
			
		
		
		} catch (Exception e) {
			System.out.println(e);
		}
		
	}

	public MenuA(JFrame frame) {
		//setting the frame to fit window
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 
		//frame.setBackground(Color.black);
		
		//music 

        
        MenuA.PlayMusic(filepath);
        
		//images from resources
		ImageIcon logo = new ImageIcon("resources/logo.png");
		ImageIcon startImage = new ImageIcon("resources/Start_Button.png");
		ImageIcon tutorialImage = new ImageIcon("resources/Tutorial_Button.png");
		ImageIcon creditsImage = new ImageIcon("resources/Credits_Button.png");
		ImageIcon settingsImage = new ImageIcon("resources/Settings-Button.png");	
		
		//color
		Color tan = Color.decode("#D2B48C");
		
		//adding the panel
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(null);
		
		mainPanel.setBounds(0,0,1600,1000);
		
		//adding the buttons
		JButton startButton = new JButton(startImage);
		startButton.setBorder(BorderFactory.createEmptyBorder());
		startButton.setContentAreaFilled(false);

		JButton tutorialButton = new JButton(tutorialImage);
		tutorialButton.setBorder(BorderFactory.createEmptyBorder());
		tutorialButton.setContentAreaFilled(false);
		
		JButton creditsButton = new JButton(creditsImage);
		creditsButton.setBorder(BorderFactory.createEmptyBorder());
		creditsButton.setContentAreaFilled(false);
		
		JButton settingsButton = new JButton(settingsImage);
		settingsButton.setBorder(BorderFactory.createEmptyBorder());
		settingsButton.setContentAreaFilled(false);
		
		//setting the bounds
		startButton.setBounds(260, 675, 190, 98);
		tutorialButton.setBounds(760, 675, 200, 100);
		creditsButton.setBounds(1010, 675, 200, 100);
		settingsButton.setBounds(510, 675, 200, 100);

		
		//adding to panel 
		
		mainPanel.add(startButton);
		mainPanel.add(tutorialButton);
		mainPanel.add(creditsButton);
		mainPanel.add(settingsButton);
		
		
		//adding the label
		JLabel logo1 = new JLabel("LOGO");
		logo1.setBounds(160, 50, 1200, 800);
		logo1.setIcon(logo);
		
		//TAN BACKGROUND
		JLabel tan1 = new JLabel("tan");
		tan1.setBounds(0, 0, 2000, 1000);
		tan1.setBackground(tan);
		tan1.setOpaque(true);
		
		//THE OUTLINE
		JLabel black = new JLabel("black");
		black.setBounds(120,25,1280, 850);
		black.setBackground(Color.black);
		black.setOpaque(true);
		
		//putting the label on the panel, the panel on the frame, and setting the frame to visible
		//mainPanel.add(black);
		
		mainPanel.add(logo1);
		mainPanel.add(black);
		mainPanel.add(tan1);
		frame.add(mainPanel);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
		frame.setVisible(true);
		
		//action listeners
		startButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				settingsButtons.bSound(file);
				System.out.println("the game has started");
				frame.remove(mainPanel);
				GameA.gameGUI(frame);
				frame.repaint();
				frame.revalidate();
			}
		});
		
		//settings button opens a new panel 
		settingsButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				settingsButtons.bSound(file);
				ImageIcon settings = new ImageIcon("resources/settings.png");
				
				JButton backButton1 = new JButton("");
				backButton1.setBounds(200,700,100,100);
				backButton1.setIcon(arrow);
				backButton1.setContentAreaFilled(false);
				backButton1.setOpaque(false);
				backButton1.setBorder(BorderFactory.createEmptyBorder());
				
			
				JPanel settingsPanel = new JPanel();
				settingsPanel.setLayout(null);
				settingsPanel.setBounds(0, 0, 1600, 1000);
				
				JLabel settingsLabel = new JLabel("Volume:");
				JLabel backSet = new JLabel();
				backSet.setIcon(settings);
				backSet.setBounds(160, 50, 1200, 800);
				backSet.setOpaque(true);
				settingsPanel.add(backButton1);
				
				//adding the sound buttons to the panel -Kara
				soundsRun.bOnePlace(frame, settingsPanel);
				soundsRun.bTwoPlace(frame, settingsPanel);
				soundsRun.bThreePlace(frame, settingsPanel);
				
				//settingsButtons.track1();
				settingsPanel.add(backSet);
				
				settingsPanel.add(black);
				settingsPanel.add(tan1);
				//settingsPanel.add(volumeButton);
				settingsPanel.add(settingsLabel);
				//settingsPanel.add(volumeSlider);

				
				frame.add(settingsPanel);
				frame.remove(mainPanel);
				frame.revalidate();
				frame.repaint();
				
				//takes us back to the main menu- Kara
				backButton1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						settingsButtons.bSound(file);
						frame.getContentPane().removeAll();
						mainPanel.add(black);
						mainPanel.add(tan1);
						frame.remove(settingsPanel);
						frame.add(mainPanel);
						frame.revalidate();
						frame.repaint();
					}
				});
			}
		});
		
		//essentially the same function as the other buttons -kara
		creditsButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				settingsButtons.bSound(file);
				ImageIcon credits = new ImageIcon("resources/credits.png");
				
				JPanel creditsPanel = new JPanel();
				creditsPanel.setLayout(null);
				creditsPanel.setBounds(0,0, 1600, 1000);
				
				JButton backButton1 = new JButton("");
				backButton1.setBounds(200,700,100,100);
				backButton1.setIcon(arrow);
				backButton1.setContentAreaFilled(false);
				backButton1.setOpaque(false);
				backButton1.setBorder(BorderFactory.createEmptyBorder());
				
				JLabel creditsLabel = new JLabel();
				creditsLabel.setIcon(credits);
				creditsLabel.setBounds(160, 50, 1200, 800);
				creditsLabel.setOpaque(true);
				
				creditsPanel.add(backButton1);
				creditsPanel.add(creditsLabel);
				creditsPanel.add(black);
				creditsPanel.add(tan1);
				
				frame.add(creditsPanel);
				frame.remove(mainPanel);
				frame.revalidate();
				frame.repaint();
				
				backButton1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						settingsButtons.bSound(file);
						frame.getContentPane().removeAll();
						frame.remove(creditsPanel);
						mainPanel.add(black);
						mainPanel.add(tan1);
						frame.add(mainPanel);
						frame.revalidate();
						frame.repaint();
					}
				});
				
			}
			
		}); 
		
		//exactly the same as the credits button, with different files -kara
		tutorialButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				settingsButtons.bSound(file);
				ImageIcon credits = new ImageIcon("resources/tutorialPic.png");
				
				JPanel creditsPanel = new JPanel();
				creditsPanel.setLayout(null);
				creditsPanel.setBounds(0,0, 1600, 1000);
				
				JButton backButton1 = new JButton("");
				backButton1.setBounds(200,700,100,100);
				backButton1.setIcon(arrow);
				backButton1.setContentAreaFilled(false);
				backButton1.setOpaque(false);
				backButton1.setBorder(BorderFactory.createEmptyBorder());
				
				JLabel creditsLabel = new JLabel();
				creditsLabel.setIcon(credits);
				creditsLabel.setBounds(160, 50, 1200, 800);
				creditsLabel.setOpaque(true);
			
				
				creditsPanel.add(backButton1);
				creditsPanel.add(creditsLabel);
				creditsPanel.add(black);
				creditsPanel.add(tan1);
				
				frame.add(creditsPanel);
				frame.remove(mainPanel);
				frame.revalidate();
				frame.repaint();
				
				backButton1.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						settingsButtons.bSound(file);
						frame.getContentPane().removeAll();
						frame.remove(creditsPanel);
						mainPanel.add(black);
						mainPanel.add(tan1);
						frame.add(mainPanel);
						frame.revalidate();
						frame.repaint();
					}
				});
				
			}
			
		}); 
		
	}
	
	
}
