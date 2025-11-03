package mainApp;


/**
 * Class: Hero
 * 
 * @author Gaurav, Luke
 * @Purpose The controllable pmc (player main character)
 * @Restriction There can only be one Hero, a second player is not accounted for
 *              yet
 * 
 *              <pre>
 * For Example:
 * 
 * Hero hero = new Hero(100, 0);
 * 
 *              </pre>
 */


public class Hero extends Character {

	/** The Constant HERO_LIVES. */
	public final static int HERO_LIVES = 3;
	
	/** The Constant HERO_SPEED. */
	public static final int HERO_SPEED = 10;
	
	/** The Constant JUMP. */
	public static final int JUMP = -8;

	/**
	 * Instantiates a new hero.
	 *
	 * @param x     the x
	 * @param y     the y
	 * @param image the image
	 */
	public Hero(int x, int y) {
		super(x, y, "resources/my personal hero.png", true);
	} // Hero

} // end Hero
