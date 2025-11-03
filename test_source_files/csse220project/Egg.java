package mainApp;

import java.util.ArrayList;

/**
 * Class: Egg
 * 
 * @author Gaurav, Khai
 * @Purpose The egg dropped by fallen enemy. Will spawn an enemy after a set
 *          amount of time.
 * @Restriction None
 * 
 *              <pre>
 * 
 *              For Example:
 * 
 *              Egg cranberry = new Egg(20,30);
 * 
 */
public class Egg extends CollidableSprite {

	/** The visual representation of the egg. */
	private static int TIME_TO_HATCH = 100;
	
	/** The current time. */
	int currentTime = 0;
	
	/** Whether or not hatching. */
	boolean hatching = false;

	/**
	 * Instantiates a new egg.
	 *
	 * @param x the x position
	 * @param y the y position
	 */
	public Egg(int x, int y) {
		super(x, y, "resources/Egg.jpg", true);

	}// Egg

	/**
	 * Update with forward stepping.
	 *
	 * @param platforms the platforms
	 */
	@Override
	public void updateWithForwardStepping(ArrayList<CollidableSprite> platforms) {
		super.updateWithForwardStepping(platforms);
		currentTime++;
		if (currentTime == TIME_TO_HATCH)
			hatching = true;
	}

	/**
	 * Gets the hatching.
	 *
	 * @return the hatching
	 */
	public boolean getHatching() {
		return hatching;
	}

} // end Egg
