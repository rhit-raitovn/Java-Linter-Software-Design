package mainApp;

/**
 * The Class JumperEnemy.
 * 
 * @ensure Add a jumpy addition to the game
 * @author Khai, Luke
 * @Restriction none
 * 
 *              <pre>
 * For Example:
 * 
 * JumperEnemy cranberry = new JumperEnemy(4, 20, hero);
 *              </pre>
 */
public class JumperEnemy extends Enemy {

	/** The delay. */
	private static int delay = 50;

	/** The i. */
	private int i;

	/**
	 * Instantiates a new jumper enemy.
	 *
	 * @param x      the x
	 * @param y      the y
	 * @param target the target
	 */
	public JumperEnemy(int x, int y, Hero target) {
		super(x, y, "resources/Enemy2.png", target);

	}

	/**
	 * Scheme.
	 *
	 * @ensures: enemy AI targets hero with strategic input
	 */
	@Override
	public void scheme() {
		super.scheme();
		if (i % delay == 0) {
			i = 0;
			int feelsJumpy = ((int) (Math.random() * 100));
			if (feelsJumpy > 33) {
				if (hero.getPhysX() <= this.getPhysX()) {
					inputs.add(new int[] { 1, 1, 0, 0 });
				} else {
					inputs.add(new int[] { 1, 0, 1, 0 });
				}
			} else {
				if (hero.getPhysX() <= this.getPhysX()) {
					inputs.add(new int[] { 1, 1, 0, 1 });
				} else {
					inputs.add(new int[] { 1, 0, 1, 1 });
				}

			}

		}
		i++;
	}

}// end Jumper Enemy
