package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.gui.Sound;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.BrickerGameManager;
import java.util.Random;

/**
 * Represents the ball object
 */
public class Ball extends GameObject {

    // Fields:
    private final Sound collisionSound;
    private final Counter collisionsCounter = new Counter();

    /**
     * Construct a new GameObject instance.
     * This is the ball object constructor. It uses it's super's constructor and saves the sound file.
     *
     * @param topLeftCorner   position of the top left corner of the ball in the window
     * @param dimensions      the dimensions of the ball
     * @param renderable      the image object of the ball
     * @param collisionSound  the sound file object of the ball's collision
     */
    public Ball(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable, Sound collisionSound) {

        super(topLeftCorner, dimensions, renderable);
        this.collisionSound = collisionSound;
    }

    /**
     * This method overwrites the OnCollisionEnter of GameObject.
     * When it collides with another object, it flips its direction.
     *
     * @param other      the object that the ball collided with
     * @param collision  the collision parameters
     */
    @Override
    public void onCollisionEnter(GameObject other, Collision collision) {
        super.onCollisionEnter(other, collision);

        // Changes direction
        Vector2 newVel = getVelocity().flipped(collision.getNormal());
        setVelocity(newVel);

        // Plays sound
        collisionSound.play();

        // Update collisions counter
        collisionsCounter.increment();
    }

    /**
     * Sets the ball velocity.
     * Its is being thrown in a random direction
     */
    public void setBallVelocity() {
        float ballVelX = BrickerGameManager.getBallSpeed(), ballVelY = BrickerGameManager.getBallSpeed();
        Random rand = new Random();
        if (rand.nextBoolean()) {
            ballVelX *= -1;
        }
        if (rand.nextBoolean()) {
            ballVelY *= -1;
        }
        this.setVelocity(new Vector2(ballVelX, ballVelY));
    }

    /**
     * Getter for number of collisions the ball had made
     * @return collisions number
     */
    public int getCollisionCount() {
        return collisionsCounter.value();
    }

}
