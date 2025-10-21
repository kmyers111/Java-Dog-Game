
//created by Grace

package MainClass;

	import java.awt.*; 
	import javax.swing.*; 
	 
	public class Story  { 
	    private JLabel label; 
	    private JButton continueButton; 
	    private String[] storyLines; 
	    private int currentLineIndex = 0; 
	    private ImageIcon back;
	 
	    public Story(JFrame frame, JPanel panel) { 
	    
	    	frame.setLayout(null);
	    	panel.setBounds(160,25,1250,900);
	    	panel.setBackground(Color.black);
	    	panel.setLayout(new BorderLayout());
	    	
	    	back = new ImageIcon("resources/backdrop.png");
	 
	        label = new JLabel("", SwingConstants.CENTER); 
	        label.setFont(new Font("dialog", Font.BOLD, 24)); 
	        label.setForeground(Color.BLACK); 
	        label.setBackground(Color.WHITE); 
	        label.setOpaque(true); 
	 
	        continueButton = new JButton("Continue"); 
	        continueButton.setForeground(Color.WHITE);
	        continueButton.setFont(new Font("", Font.BOLD, 30)); 
	        
	        continueButton.setContentAreaFilled(false);
	        continueButton.addActionListener(e -> showNextLine()); 
	        
	        panel.add(label, BorderLayout.CENTER);
	        panel.add(continueButton, BorderLayout.NORTH);
	        
	        frame.add(panel);
	 
	        frame.setVisible(true); 
	    } 
	 
	    public void displayStory(String[] storyLines) { 
	        this.storyLines = storyLines; 
	        currentLineIndex = 0; 
	        showNextLine(); 
	    } 
	    private void showNextLine() { 
	        if (currentLineIndex < storyLines.length) { 
	            label.setText("");
	            typeWriterEffect(storyLines[currentLineIndex]); 
	            //continueButton.setEnabled(false);
	            currentLineIndex++; 
	        } else { 
	            continueButton.setEnabled(false); 
	            label.setText("<html><b>LETS GO!</b></html>"); 
	           
	        } 
	    } 
	 
	    private void typeWriterEffect(String text) { 
	        new Thread(() -> { 
	            StringBuilder currentText = new StringBuilder(); 
	            for (char c : text.toCharArray()) { 
	                currentText.append(c); 
	                label.setText("<html>" + currentText.toString() + "</html>"); 
	                try { 
	                    Thread.sleep(10);  
	                } catch (InterruptedException e) { 
	                    Thread.currentThread().interrupt(); 
	                } 
	            } 
	        }).start(); 
	    } 
	} 

