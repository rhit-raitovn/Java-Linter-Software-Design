
package mainApp;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JComponent;


/**
 * Class: CanvasComponent ensures: draw all assets and handle physics
 * 
 * @author Gaurav, Luke, Khai
 * @ensures Draw all sprites. Handle game logic such as collision
 * @Restrictions There could only be one CanvasComponent, do not instantiate
 *               more <br>
 * 
 */
@SuppressWarnings("serial")
public class CanvasComponent extends JComponent {
	/** The heroes. */
	private Hero hero;
	
	/** The add baby hero. */
	private boolean addBabyHero;
	
	/** The baby hero. */
	private BabyHero babyHero;

	/** The tutorial text. */
	private Sprite tutorialText;

	/** The enemies. */
	private ArrayList<Enemy> enemies = new ArrayList<Enemy>();

	/** The eggs. */
	private ArrayList<Egg> eggs = new ArrayList<Egg>();

	/** The platforms. */
	private ArrayList<CollidableSprite> platforms = new ArrayList<CollidableSprite>();

	/** The lava. */
	private ArrayList<CollidableSprite> lavas = new ArrayList<CollidableSprite>();

	/** ghost stuff (spooky) */
	Ghost ghost;
	
	/** The ghost time counter. */
	private int ghostTimeCounter = Ghost.GHOST_TIME;

	/** The points. */
	private int points = 0;
	
	/** The lives. */
	private int lives = Hero.HERO_LIVES;
	/** The keyboard. */
	private boolean gameOver = false;
	
	/** The game won. */
	private boolean gameWon = false;

	/**
	 * Instantiates a new canvas component.
	 *
	 * @param babyHero the baby hero
	 */
	public CanvasComponent(boolean babyHero) {
		addBabyHero = babyHero; 
	}

	/**
	 * Paint component.
	 *
	 * @param g the Graphics from JComponent
	 * @Ensures draw all sprites and their hitboxes
	 */
	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		for (int i = 0; i < platforms.size(); i++) {
			platforms.get(i).drawOnScaled(g2, (int) platforms.get(i).getHitbox().getWidth(),
					(int) platforms.get(i).getHitbox().getHeight());
		}
		for (int i = 0; i < enemies.size(); i++) {
			enemies.get(i).drawOn(g2);
		}
		for (int i = 0; i < eggs.size(); i++) {
			eggs.get(i).drawOn(g2);
		}
		for (int i = 0; i < lavas.size(); i++) {
			lavas.get(i).drawOnScaled(g2, (int) lavas.get(i).getHitbox().getWidth(),
					(int) lavas.get(i).getHitbox().getHeight());
		}
		hero.drawOn(g2);
		if (addBabyHero) {
			babyHero.drawOn(g2);
		}
		if (ghostTimeCounter < 1)
			ghost.drawOn(g2);
		// drawHitboxes(g);
		tutorialText.drawOn(g2);
	}// paintComponent

	/**
	 * Adds the egg.
	 *
	 * @param x the x coordinate
	 * @param y the y coordinate
	 */
	private void addEgg(int x, int y) {

		Egg toAdd = new Egg(x, y);
		toAdd.setVy(10);
		this.eggs.add(toAdd);

	} // addEgg

	/**
	 * ensures: adds platforms based on dimension specifications
	 * 
	 * @param x      - x position of platform top left
	 * @param y      - y position of platform top left
	 * @param width  - platform width
	 * @param height - platform height
	 */
	public void addPlatform(int x, int y, int width, int height) {
		CollidableSprite platform = new CollidableSprite(x, y, "resources/PlatformTile.jpg", width, height, false);
		platforms.add(platform);
	}

	/**
	 * @ensures Draw hitboxes for all sprites that are stored in collidables.
	 * Hitboxes are utilized to handle collision between CollidableSprites
	 * 
	 * @param g Graphics from JComponent
	 */
	public void drawHitboxes(Graphics g) {
		for (int i = 0; i < platforms.size(); i++) {
			((Graphics2D) g).draw(platforms.get(i).getHitbox());
		}
		for (int i = 0; i < lavas.size(); i++) {
			((Graphics2D) g).draw(lavas.get(i).getHitbox());
		}
	} // drawHitboxes

	/**
	 * Physics tick.
	 */
	public void physicsTick() {
		if (addBabyHero && babyHero == null) {
			addBabyHero();
		} else if (addBabyHero && babyHero != null) {
		} else {
			babyHero = null;
		}
		// enemy to enemy
		for (Enemy enemyA : enemies) {
			for (Enemy enemyB : enemies) {
				if (enemyA != enemyB && enemyA.overlapsWith(enemyB)) {
					enemyA.bounce();

				}
			}
		}

		// everything movement and to platform interactions
		for (int i = 0; i < eggs.size(); i++) {
			eggs.get(i).updateWithForwardStepping(platforms);
			if (eggs.get(i).getHatching()) {
				addEnemy(eggs.get(i).getGraphivalX(), eggs.get(i).getGraphicalY() - Enemy.HITBOX_HEIGHT / 2, "jumper");
				eggs.remove(i);
				i--;
			}
		}
		for (Enemy enemy : enemies) {
			enemy.updateWithForwardStepping(platforms);
		}
		hero.updateWithForwardStepping(platforms);
		if (addBabyHero) {
			babyHero.updateWithForwardStepping(platforms);
		}

		for (int i = 0; i < enemies.size(); i++) {
			// Enemy to hero interactions
			if (enemies.get(i).overlapsWith(hero)) {
				// joust cases
				if (hero.getPhysY() + (Character.JOUST_TIE_GAP / 2) < enemies.get(i).getPhysY()) {// hero wins
					addEgg((int) enemies.get(i).getPhysX(), (int) enemies.get(i).getPhysY() + Enemy.HITBOX_HEIGHT / 2);
					enemies.remove(i);
					points += 100;
					i--;
					checkWon();
					continue;
				} else if (hero.getPhysY() - (Character.JOUST_TIE_GAP / 2) > enemies.get(i).getPhysY()) {// enemy wins
					die();
				} else {// a tie
					hero.bounce();
					enemies.get(i).bounce();
				}
			}
			// Enemy to baby hero interactions
			if (addBabyHero && enemies.get(i).overlapsWith(babyHero)) {
				// joust cases
				if (babyHero.getPhysY() + (Character.JOUST_TIE_GAP / 2) < enemies.get(i).getPhysY()) {// hero wins
					addEgg((int) enemies.get(i).getPhysX(), (int) enemies.get(i).getPhysY() + Enemy.HITBOX_HEIGHT / 2);
					enemies.remove(i);
					points += 100;
					i--;
					checkWon();
					continue;
				} else if (babyHero.getPhysY() - (Character.JOUST_TIE_GAP / 2) > enemies.get(i).getPhysY()) {// enemy
					reloadBaby();
				} else {// a tie
					babyHero.bounce();
					enemies.get(i).bounce();
				}
			}
		}
		// Egg to hero/baby hero interactions
		for (int i = 0; i < eggs.size(); i++) {
			if (eggs.get(i).overlapsWith(hero) || (addBabyHero && eggs.get(i).overlapsWith(babyHero))) {
				points += 100;
				eggs.remove(i);
				i--;
				checkWon();
			}
		}
		// Baby hero to hero interactions
		if (addBabyHero && babyHero.overlapsWith(hero)) {
			babyHero.bounce();
			hero.bounce();
		}

		// lava interactions
		for (int i = 0; i < lavas.size(); i++) {
			for (int j = 0; j < enemies.size(); j++) {
				if (enemies.get(j).overlapsWith(lavas.get(i))) {
					enemies.remove(j);
					j--;
					checkWon();
				}
			}
			if (hero.overlapsWith(lavas.get(i))) {
				die();
			}
			if (addBabyHero && babyHero.overlapsWith(lavas.get(i))) {
				reloadBaby();
			}
			for (int j = 0; j < eggs.size(); j++) {
				if (eggs.get(j).overlapsWith(lavas.get(i))) {
					eggs.remove(j);
					i--;
					checkWon();
				}
			}
		}

		// screen wrap (in one end and out the other)
		for (Enemy enemy : enemies) {
			enemy.doScreenWrap();
		}

		hero.doScreenWrap();

		if (addBabyHero) {
			babyHero.doScreenWrap();
		}

		for (Egg egg : eggs) {
			egg.doScreenWrap();
		}

		// ghost
		if (ghostTimeCounter == 0) {

		} else if (ghostTimeCounter < 0) {
			ghost.target();
			ghost.updateWithForwardStepping(new ArrayList<CollidableSprite>());
			if (hero.overlapsWith(ghost)) {
				die();
			}
			if (addBabyHero && babyHero.overlapsWith(ghost)) {
				reloadBaby();
			}
		}

		ghostTimeCounter--;
	} // physicsTick

	/**
	 * @Purpose repaint all sprites.<br>
	 *          ensures: repaint all sprites.
	 * 
	 *          Called in MainApp Called in MainApp
	 */
	public void graphicalTick() {
		repaint();
	} // graphicalTick

	/**
	 * @Ensures Handle reading the files and loading the level, call the addHero
	 * @param level - name of the level file
	 * @throws InvalidLevelFormatException handle invalid level input ensures:
	 *                                     Handle reading the files and loading the
	 *                                     level, call the addHero
	 * 
	 * @param level
	 * @throws InvalidLevelFormatException - handle invalid level input
	 */
	public void loadLevel(String level) throws InvalidLevelFormatException {
		String levelname = "";
		clearLevel();
		addHero();
		addTutorialText();
		ghost = new Ghost(60, 800, hero);

		try (Scanner in = new Scanner(level);) {
			// read level name (very cool feature)
			if (!in.next().equals("levelname:"))
				throw new InvalidLevelFormatException("ya dun messed up, no level name in file");
			levelname = in.next();
			in.next();
			// get them platforms
			if (!in.next().equals("platforms:"))
				throw new InvalidLevelFormatException("ya dun messed up, no platforms in file, that wont work silly!");
			while (!in.hasNext(";")) {
				try {
					addPlatform(in.nextInt(), in.nextInt(), in.nextInt(), in.nextInt());

				} catch (Exception e) {
					throw new InvalidLevelFormatException(
							"ya dun messed up, this bad parameters for platforms exception went and happened: "
									+ e.getLocalizedMessage());
				}
				if (!(in.hasNext(",") || in.hasNext(";")))
					throw new InvalidLevelFormatException(
							"ya dun messed up, platforms must be seperated by comas or end in semicolon silly!");
				if (in.hasNext(","))
					in.next();
			} // end while loop
			in.next();// dispose of semi colon

			// Ooooooh, lava!
			if (!in.next().equals("lavas:"))
				throw new InvalidLevelFormatException("ya dun messed up, no lavas in file, that wont work silly!");
			while (!in.hasNext(";")) {
				try {
					addLava(in.nextInt(), in.nextInt(), in.nextInt(), in.nextInt());
				} catch (Exception e) {
					throw new InvalidLevelFormatException(
							"ya dun messed up, this bad parameters for lavas exception went and happened: "
									+ e.getLocalizedMessage());
				}
				if (!(in.hasNext(",") || in.hasNext(";")))
					throw new InvalidLevelFormatException(
							"ya dun messed up, lavas must be seperated by comas or end in semicolon silly!");
				if (in.hasNext(","))
					in.next();
			} // end while loop
			in.next();// dispose of semi colon

			// put them enemies in there
			if (!in.next().equals("enemies:"))
				throw new InvalidLevelFormatException("ya dun messed up, no enemies in file, that wont work silly!");
			while (!in.hasNext(";")) {
				try {
					addEnemy(in.nextInt(), in.nextInt(), in.next());
				} catch (Exception e) {
					throw new InvalidLevelFormatException(
							"ya dun messed up, this bad parameters for enemies exception went and happened: "
									+ e.getLocalizedMessage());
				}
				if (!(in.hasNext(",") || in.hasNext(";")))
					throw new InvalidLevelFormatException(
							"ya dun messed up, enemies must be seperated by comas or end in semicolon silly!");
				if (in.hasNext(","))
					in.next();
			} // end while loop
			in.next();// dispose of semi colon

		} catch (Exception e) {
			throw new InvalidLevelFormatException("somthing has gone wrong with your \"" + levelname
					+ "\" level file, here is some confusing text:" + e.getMessage());
		}

		if (addBabyHero) {
			addBabyHero();
		}

	} // loadLevel

	/**
	 * @Ensures reloads level (typically upon death)
	 */
	public void reloadBaby() {
		babyHero = null;
		addBabyHero();
	}// reloadBaby

	/**
	 * @purpose Clear the entire level and all sprites within it
	 */
	private void clearLevel() {

		platforms.clear();
		lavas.clear();
		enemies.clear();
		eggs.clear();
		hero = null;
	}// clearLevel

	/**
	 * @Purpose Adding Hero character to the game. Hero is the player character
	 */
	private void addHero() {
		this.hero = new Hero(100, 0);
	} // addHero

	/**
	 * @Purpose Adding BabyHero character to the game. BabyHero is the second player
	 *          character
	 */
	private void addBabyHero() {
		this.babyHero = new BabyHero(50, 50);
	} //  addBabyHero

	/**
	 * Sets the hero vx.
	 *
	 * @param i the new hero vx
	 */
	public void setHeroVx(int i) {
		hero.setVx(i);
	}// setHeroVx

	/**
	 * Sets the hero vy.
	 *
	 * @param i the new hero vy
	 */
	public void setHeroVy(int i) {
		hero.setVy(i);
	} // addHero

	/**
	 * Adds the tutorial text.
	 * 
	 */
	private void addTutorialText() {
		tutorialText = new Sprite(500, 30, MainApp.readImageFile("resources/Tutorialtext.png"));
	} // addTutorialText

	/**
	 * @Purpose adds enemies to level
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @param type the type of enemy
	 */
	private void addEnemy(int x, int y, String type) {
		if (type.equals("jumper")) {
			this.enemies.add(new JumperEnemy(x, y, hero));
		} else if (type.equals("runner")) {
			this.enemies.add(new RunnerEnemy(x, y, hero));
		}
	}// addEnemy

	/**
	 * Adds the lava.
	 *
	 * @param x the x
	 * @param y the y
	 * @param width the width
	 * @param height the height
	 */
	private void addLava(int x, int y, int width, int height) {
		lavas.add(new CollidableSprite(x, y, "resources/LavaTile.png", width, height, false));
	} 

	/**
	 * @return the points
	 */
	public int getPoints() {
		return points;
	}// getPoints

	/**
	 * @Ensures returns gameOver state of the canvas
	 */
	public boolean getGameOver() {
		return gameOver;
	}// getGameOver

	/**
	 * @Ensures returns gameWon state of the canvas
	 */
	public boolean getGameWon() {
		return gameWon;
	}// getGameWon

	/**
	 * Gets the hero lives.
	 *
	 * @return the hero lives
	 */
	public int getHeroLives() {
		return lives;
	}// getHeroLives

	/**
	 * Die.
	 * 
	 * @ensure kill Hero instantly
	 */
	public void die() {
		hero.setPhysX(100);
		hero.setPhysY(0);
		lives--;
		if (lives == -1) {
			gameOver = true;
		}
	}// die

	/**
	 * Check if game is won.
	 * 
	 */
	public void checkWon() {
		if (enemies.size() == 0 && eggs.size() == 0) {
			gameWon = true;
		}
	}// checkWon

	/**
	 * Sets the baby vy.
	 *
	 * @param i the new baby vy
	 */
	public void setBabyVy(int i) {
		babyHero.setVy(i);
	}// setBabyVy

	/**
	 * Sets the baby vx.
	 *
	 * @param i the new baby vx
	 */
	public void setBabyVx(int i) {
		babyHero.setVx(i);
	}// setBabyVx

	/**
	 * Gets the adds the baby hero.
	 *
	 * @return the adds the baby hero
	 */
	public boolean getAddBabyHero() {
		return addBabyHero;
	} // getAddBabyHero

	/**
	 * Sets the adds the baby hero.
	 *
	 * @param a the new adds the baby hero
	 */
	public void setAddBabyHero(boolean a) {
		addBabyHero = a;
	}// setAddBabyHero
}// end CanvasComponent