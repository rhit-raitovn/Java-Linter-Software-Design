package mainApp;

import java.awt.Image;
import java.util.ArrayList;

/**
 * Class: Enemy
 * 
 * @author Gaurav, Luke, Khai
 * @Purpose An enemy
 * 
 *          <pre>
 * For Example:
 * 
 * Enemy enemy = new Enemy(100, 0, hero);
 * 
 *          </pre>
 */
public class Enemy extends Character {

	/** The inputs. */
	protected ArrayList<int[]> inputs = new ArrayList<int[]>();

	/** The hero. */
	protected Hero hero;

	/** The Constant HITBOX_HEIGHT. */
	public static final int HITBOX_WIDTH = 16, HITBOX_HEIGHT = 32;

	/**
	 * Instantiates a new enemy.
	 *
	 * @param x             the x
	 * @param y             the y
	 * @param image         the image
	 * @param HITBOX_WIDTH  the hitbox width
	 * @param HITBOX_HEIGHT the hitbox height
	 * @param grav          the grav
	 */
	public Enemy(int x, int y, String imagePath, Hero target) {
		super(x, y, imagePath, true);
		hero = target;
	} // Enemy

	/**
	 * Scheme.
	 */
	public void scheme() {
		inputs.clear();

	}

	/**
	 * Update the position of the instance based on its velocity and acceleration
	 *
	 * @param platforms all in-game platforms
	 */

	@Override
	public void updateWithForwardStepping(ArrayList<CollidableSprite> platforms) {
		scheme();
		// Left input
		if (inputs.size() > 0) {
			if (inputs.get(0)[1] == 1) {
				this.setVx(-6);
			}
			// Right input
			if (inputs.get(0)[2] == 1) {
				this.setVx(6);
			}
			// Up input
			if (inputs.get(0)[3] == 1) {
				this.setVy(-10);
			}
		}
		super.updateWithForwardStepping(platforms);
	}// update
}// end Enemy