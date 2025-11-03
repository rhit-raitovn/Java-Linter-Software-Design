package mainApp;

/**
 * The Class Ghost.
 * 
 * @purpose A sppoky ghost enemy
 * @author Luke, Gaurav
 * @restriction none
 * 
 *              <pre>
 * For Example:
 * 		Ghost cranberry = new Ghost(13, 20, hero);
 *              </pre>
 */
public class Ghost extends CollidableSprite {

	/** The target. */
	Hero target;

	/** The Constant GHOST_TIME. */
	public static final int GHOST_TIME = 500;

	/**
	 * Instantiates a new ghost.
	 *
	 * @param x    the x
	 * @param y    the y
	 * @param hero the hero
	 */
	public Ghost(int x, int y, Hero hero) {
		super(x, y, "resources/Ghost.png", false);
		this.target = hero;
	}

	/**
	 * Target.
	 */
	public void target() {

		if (target.getPhysX() < this.getPhysX())
			this.setAx(-.1);
		if (target.getPhysX() > this.getPhysX())
			this.setAx(.1);
		if (target.getPhysY() < this.getPhysY())
			this.setAy(-.1);
		if (target.getPhysY() > this.getPhysY())
			this.setAy(.1);
		if (this.getVx() > 1)
			setVx(1);
		else if (this.getVx() < -1)
			setVx(-1);
		if (this.getVy() > 1)
			setVy(1);
		else if (this.getVy() < -1)
			setVy(-1);
	}

	/**
	 * Sets the target.
	 *
	 * @param hero the new target
	 */
	public void setTarget(Hero hero) {
		target = hero;
	}

}// end Ghost
