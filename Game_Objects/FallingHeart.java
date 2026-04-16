package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.collisions.GameObjectCollection;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import src.brick_strategies.ReturnLifeStrategy;

/**
 * Represents the falling heart object
 */
public class FallingHeart extends GameObject {

    // Fields:
    private final GameObjectCollection gameObjectCollection;
    private final ReturnLifeStrategy returnLifeStrategy;

    /**
     * Constructs a Falling Hearts object.
     *
     * @param topLeftCorner          Position of the object, in window coordinates (pixels)
     * @param dimensions             Width and height in window coordinates
     * @param renderable             The renderable representing the object.
     *                               Used for the heart image
     * @param gameObjectCollection   Used for removing THIS from game objects when a collision occurs
     * @param returnLifeStrategy     The element to be called upon collision
     */
    public FallingHeart(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable,
                        GameObjectCollection gameObjectCollection, ReturnLifeStrategy returnLifeStrategy) {

        super(topLeftCorner, dimensions, renderable);

        this.gameObjectCollection = gameObjectCollection;
        this.returnLifeStrategy = returnLifeStrategy;
    }

    /**
     * Restricts the FallingHeart's collisions to the user-controlled Paddle only
     * @param other The other GameObject takes part in the collision
     * @return true if "other" is a Paddle or a BotPaddle, false otherwise
     */
    @Override
    public boolean shouldCollideWith(GameObject other) {
        return (other instanceof Paddle) && !(other instanceof BotPaddle) && (super.shouldCollideWith(other));
    }

    /**
     * Called when a collision is happening.
     * If it's a legal collision (with the user-controlled Paddle) - asks to be added to the life hearts
     * and then disappear from the game (removed itself from game objects)
     * @param other The GameObject with which a collision occurred.
     * @param collision Information regarding this collision.
     *                  A reasonable elastic behavior can be achieved with:
     *                  setVelocity(getVelocity().flipped(collision.getNormal()));
     */
    @Override
    public void onCollisionEnter(GameObject other, Collision collision) {

        // Asks to be added to the life hearts
        returnLifeStrategy.addLifeHearts();

        // Removes itself from game objects
        gameObjectCollection.removeGameObject(this);

    }
}
