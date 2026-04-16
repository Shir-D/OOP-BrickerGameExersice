package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.collisions.GameObjectCollection;
import danogl.gui.UserInputListener;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;

/**
 * Represents the BotPaddle created as a result of AnotherPaddleStrategy activation
 */
public class BotPaddle extends Paddle {

    // Fields:
    private final Counter lives;
    private final GameObjectCollection gameObjects;

    /**
     * Construct a new GameObject instance.
     * This constructor creates the paddle object.
     *
     * @param topLeftCorner    the top left corner of the position of the text object
     * @param dimensions       the size of the text object
     * @param renderable       the image file of the paddle
     * @param inputListener    the input listener which waits for user inputs and acts on them.
     * @param windowDimensions the dimensions of the screen, to know the limits for paddle movements.
     * @param minDistFromEdge  minimum distance allowed for the paddle from the edge of the walls
     */
    public BotPaddle(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable, UserInputListener inputListener,
                     Vector2 windowDimensions, int minDistFromEdge, Counter lives, GameObjectCollection gameObjects) {

        super(topLeftCorner, dimensions, renderable, inputListener, windowDimensions, minDistFromEdge);
        this.lives = lives;
        this.gameObjects = gameObjects;
    }

    /**
     * When being collided, loses one life (out of three).
     * If lives run out (got to three) - the BotPaddle is being destroyed.
     * @param other The GameObject with which a collision occurred.
     * @param collision Information regarding this collision.
     *                  A reasonable elastic behavior can be achieved with:
     *                  setVelocity(getVelocity().flipped(collision.getNormal()));
     */
    @Override
    public void onCollisionEnter(GameObject other, Collision collision) {
        super.onCollisionEnter(other, collision);

        lives.increment();

        if (lives.value() == 3) {
            gameObjects.removeGameObject(this);
        }
    }
}
