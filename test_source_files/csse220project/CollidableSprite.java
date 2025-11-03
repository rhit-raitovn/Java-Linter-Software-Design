package mainApp;

import java.awt.Image;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

/**
 * The Class CollidableSprite.
 * 
 * @author Gaurav, Khai, Luke
 * @Purpose an abstract class inherited from sprite. Used for sprites that have
 *          collisions.
 * @Restiction none
 * 
 * <pre>
 * For Example:
 * 		CollidableSprite cranberry = new CollidableSprite(30, 40, "resources/cranberryImage.png", true)
 * </pre>
 */
public class CollidableSprite extends Sprite {
	// Unnecessary because we only need Rectangle.Double
	// private double physX;

	/** The velocity X direction. */
	// private double physY;
	private double velocityX;

	/** The velocity Y direction. */
	private double velocityY;

	/** The acceleration X direction. */
	private double accelerationX;

	/** The acceleration Y direction. */
	private double accelerationY; // not net acceleration, it's all acceleration but gravity

	/** Whether affected by gravity. */
	private boolean affectedByGravity;

	/** The Constant GRAVITY. */
	public static final double GRAVITY = 0.3;

	/** The Constant FRICTION. */
	public static final double FRICTION = 0.9;

	/** The hitbox. */
	private Rectangle2D.Double hitbox;

	/**
	 * Instantiates a new collidable sprite.
	 *
	 * @param x            the x
	 * @param y            the y
	 * @param image        the image
	 * @param grav         affected by gravity or not
	 */
	public CollidableSprite(int x, int y, String imagePath, boolean grav) {
		super(x, y, MainApp.readImageFile(imagePath));
		this.hitbox = new Rectangle2D.Double(x, y, MainApp.readImageFile(imagePath).getWidth(null),
				MainApp.readImageFile(imagePath).getHeight(null));
		affectedByGravity = grav;
	}// CollidableSprite

	/**
	 * Instantiates a new collidable sprite with hitboxes.
	 *
	 * @param x the x
	 * @param y the y
	 * @param imagePath the image path
	 * @param hitboxWidth the hitbox width
	 * @param hitboxHeight the hitbox height
	 * @param grav the affected by gravity or not
	 */
	public CollidableSprite(int x, int y, String imagePath, int hitboxWidth, int hitboxHeight, boolean grav) {
		super(x, y, MainApp.readImageFile(imagePath));
		this.hitbox = new Rectangle2D.Double(x, y, hitboxWidth, hitboxHeight);
		affectedByGravity = grav;
	}// CollidableSprite

	/**
	 * Update the position of the instance based on its velocity and acceleration.
	 * 
	 * Also handles Forward stepping collision and checks, forward stepping until we
	 * hit any of the platform
	 * 
	 * @param platforms the arrayList of platforms
	 */
	public void updateWithForwardStepping(ArrayList<CollidableSprite> platforms) {
		velocityX = (velocityX * FRICTION) + accelerationX;
		velocityY = (velocityY * FRICTION) + accelerationY;
		if (affectedByGravity) {
			velocityY = velocityY + GRAVITY;
		}

		// Each step
		double vMag = Math.sqrt(Math.pow(velocityX, 2) + Math.pow(velocityY, 2));
		double unitX = (velocityX / vMag);
		double unitY = (velocityY / vMag);

		// Forward stepping for x (makes sense because vMag*unitX = velocityX)
		for (double i = 0; i < vMag; i++) {
			setPhysX(getPhysX() + unitX);
			if (collisionCheck(platforms)) {
				setPhysX(getPhysX() - unitX);
				setAx(0);
				setVx(0);
				break;
			}
		}

		// Forward stepping for y (makes sense because vMag*unitY = velocityY)
		for (double i = 0; i < vMag; i++) {
			setPhysY(getPhysY() + unitY);
			if (collisionCheck(platforms)) {
				setPhysY(getPhysY() - unitY);
				break;
			}
		}

		super.x = (int) Math.round(hitbox.getX());
		super.y = (int) Math.round(hitbox.getY());
	}// updateWithForwardStepping

	/**
	 * Collision check.
	 *
	 * @param collidables the collidables
	 * @return true, if successful
	 */
	public boolean collisionCheck(ArrayList<CollidableSprite> platforms) {
		for (CollidableSprite p2 : platforms) {
			if (this != p2 && this.overlapsWith(p2)) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Overlaps with.
	 *
	 * @param p2 another instance of CollidableSprite
	 * @return true, if successful
	 */
	public boolean overlapsWith(CollidableSprite p2) {
		return this.hitbox.intersects(p2.hitbox);
	}// overlapsWith

	/**
	 * Gets the physics x position.
	 *
	 * @return the physics x position
	 */
	public double getPhysX() {
		return hitbox.getX();
	}// getPhysX

	/**
	 * Sets the physics x position.
	 *
	 * @param physX the new physics x position
	 */
	public void setPhysX(double physX) {
		hitbox.setFrame(physX, hitbox.getY(), hitbox.width, hitbox.height);
	}// setPhysX

	/**
	 * Gets the physics y position.
	 *
	 * @return the phys y position
	 */
	public double getPhysY() {
		return hitbox.getY();
	}// getPhysY

	/**
	 * Sets the physics y position.
	 *
	 * @param physY the new physics y position
	 */
	public void setPhysY(double physY) {
		hitbox.setFrame(hitbox.getX(), physY, hitbox.width, hitbox.height);
	}// setPhysY

	/**
	 * Gets the velocityX.
	 *
	 * @return the velocityX
	 */
	public double getVx() {
		return velocityX;
	}// getVx

	/**
	 * Sets the velocityX.
	 *
	 * @param vx the new velocityX
	 */
	public void setVx(double vx) {
		this.velocityX = vx;
	}// setVx

	/**
	 * Gets the velocityY.
	 *
	 * @return the velocityY
	 */
	public double getVy() {
		return velocityY;
	}// getVy

	/**
	 * Sets the velocityY.
	 *
	 * @param vy the new velocityY
	 */
	public void setVy(double vy) {
		this.velocityY = vy;
	}// setVy

	/**
	 * Gets the accelerationX.
	 *
	 * @return the accelerationX
	 */
	public double getAx() {
		return accelerationX;
	}// getAx

	/**
	 * Sets the accelerationX.
	 *
	 * @param ax the new accelerationX
	 */
	public void setAx(double ax) {
		this.accelerationX = ax;
	}// setAx

	/**
	 * Gets the accelerationY.
	 *
	 * @return the accelerationY
	 */
	public double getAy() {
		return accelerationY;
	}// getAy

	/**
	 * Sets the accelerationY.
	 *
	 * @param ay the new accelerationY
	 */
	public void setAy(double ay) {
		this.accelerationY = ay;
	}// setAy

	/**
	 * Gets the hitbox.
	 *
	 * @return the hitbox
	 */
	public Rectangle2D.Double getHitbox() {
		return hitbox;
	}// getHitbox

	/**
	 * Sets the hitbox.
	 *
	 * @param hitbox the new hitbox
	 */
	public void setHitbox(Rectangle2D.Double hitbox) {
		this.hitbox = hitbox;
	} // setHitbox

	/**
	 * Do screen wrap.
	 * 
	 * @ensure hero will be teleported to the other side of the screen <br>
	 * when at the left or right boundary (like pac-man)
	 */
	public void doScreenWrap() {
		if (this.getPhysX() < -this.getWidth())
			this.setPhysX(MainApp.WINDOW_SIZE + this.getWidth());
		else if (this.getPhysX() > MainApp.WINDOW_SIZE + this.getWidth())
			this.setPhysX(-this.getWidth());
	}// doScreenWrap
	
	
	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public double getWidth() {
		return this.getHitbox().getWidth();
	}// getWidth

	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public double getHeight() {
		return this.getHitbox().getHeight();
	}// getHeight

} // end CollidableSprite
