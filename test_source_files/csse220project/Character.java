package mainApp;

import java.awt.Image;
import java.util.Random;

/**
 * Class: Character
 * 
 * @author Gaurav, Luke, Khai
 * @Purpose To avoid code duplication between the Hero and Enemy classes
 * @Restriction none
 * 
 * @Note No need to instantiate this class
 * 
 */
public abstract class Character extends CollidableSprite {
	// TODO add minimum velocity code for when you collide to Character

	/** The Constant JOUST_TIE_GAP. */
	public static final int JOUST_TIE_GAP = 10;

	/** The bounciness. */
	private static double BOUNCINESS = 2;

	/** The bouncefrequency. */
	private static int BOUNCEFREQUENCY = 7;

	/** The random. */
	private Random random = new Random();

	/**
	 * Defines a new character.
	 *
	 * @param x            the x position
	 * @param y            the y position
	 * @param image        the image of the sprite
	 * @param hitboxWidth  the hitbox width
	 * @param hitboxHeight the hitbox height
	 * @param grav         affected by gravity
	 */
	public Character(int x, int y, String imagePath, boolean grav) {
		super(x, y, imagePath, grav);
	}

	/**
	 * Bounce.
	 * 
	 * @ensures handle bounce between characters
	 */
	public void bounce() {
		this.setVx(this.getVx() * -1);
		this.setVy(this.getVy() * -1);
		if (random.nextInt() % BOUNCEFREQUENCY == 0) {
			this.setVx(this.getVx() * BOUNCINESS);
			this.setVy(this.getVy() * BOUNCINESS);
		}
	}// bounce

}// end Character
