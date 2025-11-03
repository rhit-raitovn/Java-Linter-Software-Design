package mainApp;

/**
 * The Class RunnerEnemy.
 * 
 * @ensure Add a haesty enemy to the game
 * @author Khai, Luke, Gaurav
 * @Restriction none
 * 
 *              <pre>
 * For Example:
 * 
 * RunnerEnemy cranberry = new RunnerEnemy(4, 20, hero);
 *              </pre>
 */
public class RunnerEnemy extends Enemy {
	private static int delay = 15;
	private int i = 0;

	/**
	 * Instantiates a new runner enemy.
	 *
	 * @param x      the x
	 * @param y      the y
	 * @param target the target
	 */
	public RunnerEnemy(int x, int y, Hero target) {
		super(x, y, "resources/Enemy.png", target);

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
			if (hero.getPhysX() < this.getPhysX()) {
				inputs.add(new int[] { 1, 1, 0, 0 });
			} else if (hero.getPhysX() > this.getPhysX()) {
				inputs.add(new int[] { 1, 0, 1, 0 });
			}

		}
		i++;
	}
}// end RunnerEnemy
