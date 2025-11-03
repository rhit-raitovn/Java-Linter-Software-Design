package mainApp;

import java.awt.Graphics2D;
import java.awt.Image;

/**
 * Class: Sprite
 * 
 * @author Gaurav, Khai, Luke
 * @Purpose Created to eliminate duplicating code when instantiating objects in <br>
 *          the game. As all objects within the game all have an x and a y <br>
 *          position, as well as its own visual representation attatched to it.
 * 
 *          <pre>
 *          For Example: 
 * 
 *          Sprite cranberry = new Sprite(30,20, image = 'cranberry.jpg')
 */
public class Sprite {

	/** The x position. */
	// Top left corner;
	protected int x;

	/** The y position. */
	protected int y;

	/** The image attached to the sprite */
	private Image img;

	/**
	 * Gets the graphical x position.
	 *
	 * @return the x position
	 */
	public int getGraphivalX() {
		return x;
	}

	/**
	 * Sets the graphical x position.
	 *
	 * @param x the new x position
	 */
	public void setGraphicalX(int x) {
		this.x = x;
	}

	/**
	 * Gets the graphical y position.
	 *
	 * @return the y position
	 */
	public int getGraphicalY() {
		return y;
	}

	/**
	 * Sets the graphical y position.
	 *
	 * @param y the new y position
	 */
	public void setGraphicalY(int y) {
		this.y = y;
	}

	/**
	 * Instantiates a new sprite.
	 *
	 * @param x     the x position
	 * @param y     the y position
	 * @param image the image
	 */
	public Sprite(int x, int y, Image image) {
		img = image;
		this.x = x;
		this.y = y;
	}

	/**
	 * Draw on.
	 *
	 * @param g Graphics2D
	 */
	public void drawOn(Graphics2D g) {
		g.drawImage(img, x, y, null);
	}
	
	/**
	 * Draw on scaled.
	 *
	 * @param g the g
	 * @param width the width
	 * @param height the height
	 */
	public void drawOnScaled(Graphics2D g, int width, int height) {
		g.drawImage(img, x, y, width, height, null);
	}// drawOnScaled
}// end Sprite
