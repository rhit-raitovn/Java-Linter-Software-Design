package mainApp;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

// TODO: Auto-generated Javadoc
/**
 * Class: MainApp
 * 
 * @author Gaurav, Luke, and Khai Team Name: Microsoft Anime Boys
 * @Purpose Top level class for CSSE220 Project containing main method
 * @Restrictions None
 * 
 * 
 * 
 */

public class MainApp {
	/** Delay for each tick **/
	private final int DELAY = 20;
	/** List of levels **/
	private ArrayList<String> levels = new ArrayList<String>();
	/** Current level chosen **/
	private int levelIndex = 0;
	/** The canvas the game is played on **/
	private CanvasComponent canvas = new CanvasComponent(false);
	/** The window frame **/
	private JFrame frame = new JFrame();
	/** The messages at the top during gameplay **/
	private JPanel gamePlayMessage = new JPanel();
	
	/** The points label. */
	private JLabel pointsLabel = new JLabel("Points:0");
	
	/** The lives label. */
	private JLabel livesLabel = new JLabel("              Lives:" + Integer.toString(Hero.HERO_LIVES));
	/** Game over screen message **/
	private JPanel gameOverMessage = new JPanel();
	
	/** The game over label 1. */
	private JLabel gameOverLabel1 = new JLabel("Game over, deude!");
	
	/** The game over label 2. */
	private JLabel gameOverLabel2 = new JLabel("Press enter to continue!");
	/** Game won screen message **/
	private JPanel gameWonMessage = new JPanel();
	
	/** The game won label 1. */
	private JLabel gameWonLabel1 = new JLabel("Game won, bromigo!");
	
	/** The game won label 2. */
	private JLabel gameWonLabel2 = new JLabel("Press enter to continue!");

	/** The win. */
	private boolean win;
	
	/** The lose. */
	private boolean lose;

	/** The Constant WINDOW_SIZE. */
	public final static int WINDOW_SIZE = 860;

	/** The Constant JUMP_DELAY. */
	// booleans for hero control
	private static final int JUMP_DELAY = 10;
	
	/** The jump delay count. */
	private int jumpDelayCount = 0;
	
	/** The baby jump delay count. */
	private int babyJumpDelayCount = 0; 

	/** The up. */
	private boolean up = false;
	
	/** The right. */
	private boolean right = false;
	
	/** The left. */
	private boolean left = false;
	
	/** The g pressed. */
	private boolean gPressed = false;
	
	/** The v pressed. */
	private boolean vPressed = false;
	
	/** The b pressed. */
	private boolean bPressed = false;

	/** The keyboard listener **/
	private KeyListener keyboard = new KeyListener() {
		@Override
		public void keyPressed(KeyEvent k) {
			// Checks for not in game over state
			if (canvas != null) {
				int key = k.getKeyCode();

				switch (key) {
				case KeyEvent.VK_LEFT:
					left = true;
					break;
				case KeyEvent.VK_RIGHT:
					right = true;
					break;
				case KeyEvent.VK_UP:
					up = true;
					break;
				case KeyEvent.VK_G:
					if (canvas.getAddBabyHero()) {
						gPressed = true;
					}
					break;
				case KeyEvent.VK_V:
					if (canvas.getAddBabyHero()) {
						vPressed = true;
					}
					break;
				case KeyEvent.VK_B:
					if (canvas.getAddBabyHero()) {
						bPressed = true;
					}
					break;
				case KeyEvent.VK_U:

					levelIndex++;
					if (levelIndex == levels.size())
						levelIndex = 0;
					try {
						canvas.loadLevel(levels.get(levelIndex));
					} catch (InvalidLevelFormatException e) {
						System.err.println(e.getMessage());
					}
					break;
				case KeyEvent.VK_D:
					levelIndex--;
					if (levelIndex == -1)
						levelIndex = levels.size() - 1;
					try {
						canvas.loadLevel(levels.get(levelIndex));
					} catch (InvalidLevelFormatException e) {
						System.err.println(e.getMessage());
					}
					break;
				case KeyEvent.VK_SPACE:
					canvas.setAddBabyHero(true);
					break;
				}
			} else {

				// restarts game if over
				if (k.getKeyCode() == KeyEvent.VK_ENTER) {
					if (win && !lose) {
						frame.remove(gameWonMessage);
						canvas = new CanvasComponent(false);
						loadAllLevels();
						frame.add(canvas);

					} else if (lose && !win) {
						frame.remove(gameOverMessage);
						canvas = new CanvasComponent(false);
						loadAllLevels();
						frame.add(canvas);
						frame.add(gamePlayMessage, BorderLayout.NORTH);
					}
					canvas.setPreferredSize(new Dimension(WINDOW_SIZE, WINDOW_SIZE));
					t.start();
					frame.setVisible(true);
					frame.repaint();
				}
			}

		}

		@Override
		public void keyReleased(KeyEvent k) {
			if (canvas != null) {
				int key = k.getKeyCode();
				switch (key) {
				case KeyEvent.VK_LEFT:
					left = false;
					break;
				case KeyEvent.VK_RIGHT:
					right = false;
					break;
				case KeyEvent.VK_UP:
					if (!canvas.getGameOver()) { 
						up = false;
					}
					break;
				case KeyEvent.VK_G:
					gPressed = false;
					break;
				case KeyEvent.VK_V:
					vPressed = false;
					break;
				case KeyEvent.VK_B:
					if (!canvas.getGameOver()) {
						bPressed = false;
					}
					break;
				}
			}
		}

		@Override
		public void keyTyped(KeyEvent k) {

		}
	};// end of key listener
		
	/** The t. */
	// Game starts here
	private Timer t;

	/**
	 * @Ensures runs the app
	 */
	private void runApp() {
		// Initializes game over
		gameOverMessage.add(gameOverLabel1, BorderLayout.NORTH);
		gameOverMessage.add(gameOverLabel2, BorderLayout.SOUTH);

		// Initializes and adds game message
		gamePlayMessage.add(pointsLabel, BorderLayout.NORTH);
		gamePlayMessage.add(livesLabel, BorderLayout.SOUTH);
		frame.add(gamePlayMessage, BorderLayout.NORTH);

		// Initializes game won
		gameWonMessage.add(gameWonLabel1, BorderLayout.NORTH);
		gameWonMessage.add(gameWonLabel2, BorderLayout.SOUTH);

		// manages levels
		File fileA = new File("resources/levels/FileFormatDraft1.txt");
		String levelA = readLevelFile(fileA);

		File fileB = new File("resources/levels/Level 1");
		String levelB = readLevelFile(fileB);

		File fileF = new File("resources/levels/ClasicLevel");
		String levelF = readLevelFile(fileF);

		levels.add(levelF);
		levels.add(levelB);

		levels.add(levelA);

		loadAllLevels();

		// Adds and sets canvas
		frame.add(canvas);
		canvas.setPreferredSize(new Dimension(WINDOW_SIZE, WINDOW_SIZE));
		frame.setTitle("Joust Game - group 505");
		frame.pack();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);

		// central timer that controlls game ticks
		t = new Timer(DELAY, new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				if (canvas.getGameOver()) {
					gameOverScreen();
				} else if (canvas.getGameWon()) {
					gameWonScreen();
					levelIndex++;
				} else {
					if (left)
						canvas.setHeroVx(-Hero.HERO_SPEED);
					if (right)
						canvas.setHeroVx(Hero.HERO_SPEED);
					if (up & jumpDelayCount <= 0) {

						canvas.setHeroVy(Hero.JUMP);
						jumpDelayCount = JUMP_DELAY;
					}
					jumpDelayCount--;

					if (vPressed)
						canvas.setBabyVx(-BabyHero.BABY_SPEED);
					if (bPressed)
						canvas.setBabyVx(BabyHero.BABY_SPEED);
					if (gPressed & babyJumpDelayCount <= 0) {
						canvas.setBabyVy(BabyHero.JUMP);
						babyJumpDelayCount = JUMP_DELAY;
					}
					babyJumpDelayCount--;

					canvas.physicsTick();
					pointsLabel.setText("Points:" + Integer.toString(canvas.getPoints()));
					livesLabel.setText("              Lives:" + Integer.toString(canvas.getHeroLives()));
					canvas.graphicalTick();
				}
			}
		});
		// Instantiate KeyListenser for pmc (player main character)

		frame.addKeyListener(keyboard);
		t.start();

	} // runApp

	/**
	 * @Ensures handles exception for a improperly formated level file by loading a
	 *          blank level instead
	 */
	private void handleBadLevel() {
		File fileEmpty = new File("resources/levels/EmptyLevel");
		String levelEmpty = readLevelFile(fileEmpty);
		levels.add(levelEmpty);
		frame.addKeyListener(keyboard);
	}

	/**
	 * @Ensures Read level file in order to create files
	 * @param file
	 * @return A string containing code for level generation
	 */
	public static String readLevelFile(File file) {
		String toReturn = "";
		try (Scanner in = new Scanner(file)) {
			while (in.hasNextLine()) {
				toReturn += in.nextLine() + "\n";
			}
		} catch (IOException e) {
			System.out.println("Make sure all files are valid");
		}
		return toReturn;
	} // readFile

	/**
	 * @Ensures returns the Image object for the given file
	 *
	 * @param fileName the path of the image file
	 */
	public static Image readImageFile(String fileName) {
		Image img = null;
		try {
			img = ImageIO.read(new File(fileName));

		} catch (IOException ioe) {
			// TODO i should delete later
			System.out.println("Make sure texture at " + fileName + " is valid, exception: " + ioe.getMessage());
		}
		return img;
	}

	/**
	 * @Ensures Sets conditions for game over
	 *
	 */
	public void gameOverScreen() {
		win = false;
		lose = true;
		up = false;
		right = false;
		left = false;
		gPressed = false;
		vPressed = false;
		bPressed = false;
		t.stop();
		frame.remove(canvas);
		frame.remove(gamePlayMessage);
		canvas = null;
		frame.add(gameOverMessage);
		gameOverLabel1.setFont(new Font("Serif", Font.BOLD, 90));
		frame.setVisible(true);
		frame.repaint();
	}

	/**
	 * @Ensures Sets conditions for game won
	 *
	 */
	public void gameWonScreen() {
		win = true;
		lose = false;
		up = false;
		right = false;
		left = false;
		gPressed = false;
		vPressed = false;
		bPressed = false;
		t.stop();
		frame.remove(canvas);
		canvas = null;
		frame.add(gameWonMessage);
		gameWonLabel1.setFont(new Font("Serif", Font.BOLD, 90));
		frame.setVisible(true);
		frame.repaint();
	}

	/**
	 * @Ensures Gets level loading started
	 */
	public void loadAllLevels() {

//		// Invalid level testing code
//		try {
//			canvas.loadLevel(levelBad);
//		} catch (InvalidLevelFormatException e) {
//			System.err.println(e.getMessage());
//			handleBadLevel();
//		}

		if (levelIndex == levels.size()) {
			levelIndex = 0;
		}
		if (levelIndex == -1) {
			levelIndex = levels.size() - 1;
		}
		try {
			canvas.loadLevel(levels.get(levelIndex));
		} catch (InvalidLevelFormatException e) {
			System.err.println(e.getMessage());
			handleBadLevel();
		}
	}

	/**
	 * @Ensures runs the application
	 * 
	 * @param args unused
	 */
	public static void main(String[] args) {
		MainApp mainApp = new MainApp();

		mainApp.runApp();

	} // main

} // end MainApp