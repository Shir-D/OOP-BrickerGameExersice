package src.brick_strategies;

// Imports:
import danogl.GameObject;
import danogl.util.Counter;

/**
 * An interface representing a (brick's) collision strategy template
 */
public interface CollisionStrategy {

    /**
     * Represents the brick's strategies that are being activated when a collision is detected
     *
     * @param collidedObj    the object that was collided (the brick)
     * @param colliderObj    the object that collided with the brick
     * @param bricksCounter  counts bricks remain in the game
     */
    void onCollision(GameObject collidedObj, GameObject colliderObj, Counter bricksCounter);
}
