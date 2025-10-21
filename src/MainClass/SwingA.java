package MainClass;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class SwingA {

	//creates the main frame that the game runs out of and sets the settings
	JFrame mframe = new JFrame("Delhi Dogs"); {
		mframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mframe.setExtendedState(JFrame.MAXIMIZED_BOTH);
		mframe.setLayout(null);
		Color tan = Color.decode("#D2B48C");
		mframe.setBackground(tan);

		//runs the menu method with the frame parameter
		new MenuA(mframe);

	}
}
