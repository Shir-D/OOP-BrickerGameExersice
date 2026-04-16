package src.brick_strategies;

// Imports:
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.util.Counter;

/**
 * Represents a basic response / strategy (of a brick) when a collision occurs
 */
public class BasicStrategy implements CollisionStrategy {

    // Fields:
    private final GameObjectCollection gameObjects;

    /**
     * The constructor of the Basic Strategy.
     * @param gameObjects - An object which holds all game objects of the game running.
     */
    public BasicStrategy(GameObjectCollection gameObjects) {
        this.gameObjects = gameObjects;
    }

    /**
     * When a brick detects a collision, this method is being called.
     * It activates the basic strategy:
     * It decrements the number of active bricks on the screen and removes the current brick from the screen
     * and from game objects.
     * @param collidedObj    the object that was collided (the brick)
     * @param colliderObj    the object that collided with the brick (the ball).
     * @param bricksCounter  counts bricks remain in the game
     */
    @Override
    public void onCollision(GameObject collidedObj,
                            GameObject colliderObj,
                            Counter bricksCounter) {

        if (gameObjects.removeGameObject(collidedObj)) {
            bricksCounter.decrement();
        }
    }
}