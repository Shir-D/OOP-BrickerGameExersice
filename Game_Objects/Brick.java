package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.collisions.Collision;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.brick_strategies.CollisionStrategy;

/**
 * Represents a brick
 */
public class Brick extends GameObject {

    // Fields:
    private final CollisionStrategy[] strategies;
    private final Counter bricksCounter;

    /**
     * Construct a new GameObject instance.
     * This constructor extends the super's GameObject constructor, and also saves the given strategies that will be
     * activated when hit.
     *
     * @param topLeftCorner  the position in the window the top left corner of the object will be placed.
     * @param dimensions     the 2d dimensions of the object on the screen.
     * @param renderable     the image object to display on the screen.
     * @param strategies     the strategies that will be used when the brick breaks.
     */
    public Brick(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable, CollisionStrategy[] strategies,
                 Counter counter) {

        super(topLeftCorner, dimensions, renderable);

        // Copying the strategies array
        this.strategies = new CollisionStrategy[strategies.length];
        System.arraycopy(strategies, 0, this.strategies, 0, strategies.length);

        bricksCounter = counter;
    }

    /**
     * This is an override method for GameObject's onCollisionEnter.
     * When the game detects a collision between the two objects, it activates the strategies of the brick
     * @param other      the object this brick has collided with
     * @param collision  the attributes of the collision that occurred.
     */
    @Override
    public void onCollisionEnter(GameObject other, Collision collision) {
        super.onCollisionEnter(other, collision);

        // Performs the brick's strategies
        for (CollisionStrategy strategy : strategies) {
            if (strategy != null) {
                strategy.onCollision(this, other, bricksCounter);
            }
        }
    }
}
