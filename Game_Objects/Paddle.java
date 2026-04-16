package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.gui.UserInputListener;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import java.awt.event.KeyEvent;

/**
 * Represents the paddle that is moved by the user
 */
public class Paddle extends GameObject {

    // Fields:
    public static final int MOVE_SPEED = 600;
    private final UserInputListener inputListener;
    private final Vector2 windowDimensions;
    private final int minDistFromEdge;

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
    public Paddle(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable,
                  UserInputListener inputListener, Vector2 windowDimensions, int minDistFromEdge) {

        super(topLeftCorner, dimensions, renderable);

        this.inputListener = inputListener;
        this.windowDimensions = windowDimensions;
        this.minDistFromEdge = minDistFromEdge;
    }

    /**
     * This method is overwritten from GameObject.
     * If right and/or left key is recognised as pressed by the input listener, it moves the paddle, and check that it
     * doesn't move past the borders.
     * @param deltaTime Unused
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        Vector2 movementDir = Vector2.ZERO;

        // Moves paddle left if left key is pressed, and makes sure it doesn't move past the left border
        if (inputListener.isKeyPressed(KeyEvent.VK_LEFT)) {
            if (this.getCenter().x() - this.getDimensions().x()/2 - minDistFromEdge >= 0) {
                movementDir = movementDir.add(Vector2.LEFT);
            }
        }

        // Moves paddle right if right key is pressed, and makes sure it doesn't move past the right border
        if (inputListener.isKeyPressed(KeyEvent.VK_RIGHT)) {
            if ((this.getCenter().x() + this.getDimensions().x()/2 + minDistFromEdge) <= windowDimensions.x()) {
                movementDir = movementDir.add(Vector2.RIGHT);
            }
        }

        setVelocity(movementDir.mult(MOVE_SPEED));
    }
}