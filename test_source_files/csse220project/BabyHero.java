package mainApp;

/**
 * The Class BabyHero.
 * 
 * @author Luke
 * @purpose A baby hero, features can be found in M4 Extra Feature List
 * @restriction Currently, only one baby hero is implemented, adding another
 *              does not mean you get 3 separate controllable characters
 * 
 *              <pre>
 * For Example :
 * 		BabyHero (12, 23);
 *              </pre>
 * 
 * 
 */
public class BabyHero extends Character {

	/** The Constant BABY_SPEED. */
	public static final int BABY_SPEED = 5;

	/** The Constant JUMP. */
	public static final int JUMP = -8;

	/**
	 * Instantiates a new baby hero.
	 *
	 * @param x the x
	 * @param y the y
	 */
	public BabyHero(int x, int y) {
		super(x, y, "resources/my baby hero.png", true);
	} // BabyHero

} // end BabyHero
