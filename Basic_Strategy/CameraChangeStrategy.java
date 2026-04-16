package src.brick_strategies;

// Imports:
import danogl.GameManager;
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.rendering.Camera;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.BrickerGameManager;
import src.gameobjects.Ball;
import src.gameobjects.DetectBallCollisions;
import src.gameobjects.MockBall;
import static danogl.collisions.Layer.UI;

/**
 * Represents the strategy of changing the camera to follow the ball when the brick is hit
 */
public class CameraChangeStrategy implements CollisionStrategy {

    // Fields:
    private final BasicStrategy basicStrategy;
    private final Ball ball;
    private final GameManager gameManager;
    private final GameObjectCollection gameObjects;
    private DetectBallCollisions ballCollisionsDetector;

    /**
     * Constructor of the Strategy object.
     *
     * @param basicStrategy    Each brick has the basic strategy
     * @param gameObjects      All game objects collection
     * @param ball             The object to be followed by the camera
     * @param gameManager      Used for changing the camera
     */
    public CameraChangeStrategy(BasicStrategy basicStrategy, GameObjectCollection gameObjects,
                                Ball ball, GameManager gameManager) {

        this.basicStrategy = basicStrategy;
        this.gameObjects = gameObjects;
        this.ball = ball;
        this.gameManager = gameManager;
    }

    /**
     * Activates the brick strategies when hit:
     * Sets camera to follow the ball until it hits 4 objects
     *
     * @param collidedObj    the object that was collided (the brick)
     * @param colliderObj    the object that collided with the brick
     * @param bricksCounter  counts bricks remain in the game
     */
    @Override
    public void onCollision(GameObject collidedObj, GameObject colliderObj, Counter bricksCounter) {

        basicStrategy.onCollision(collidedObj, colliderObj, bricksCounter);

        // Checks if the brick was hit by a ball (THE ball) and not by a Puck / MockBall
        if ((colliderObj instanceof Ball) && !(colliderObj instanceof MockBall)) {

            // Sets the camera to follow the ball
            setDetectiveCamera();

            // Creates an element that is responsible for detecting the ball collisions
            ballCollisionsDetector = new DetectBallCollisions(
                    Vector2.ZERO,
                    Vector2.ZERO,
                    null,
                    ball,
                    this
            );

            // Adds the detector to game objects
            gameObjects.addGameObject(ballCollisionsDetector, UI);

        }
    }

    /**
     * Sets the camera to follow the ball, if it is not doing it already
     */
    private void setDetectiveCamera() {
        if (gameManager.getCamera() == null) {
            gameManager.setCamera(new Camera(
                    ball,
                    Vector2.ZERO,
                    BrickerGameManager.getWindowDimensions().mult(1.2f),
                    BrickerGameManager.getWindowDimensions()
            ));
        }
    }

    /**
     * Turns off the detective camera if the detector detects 4 collisions of the ball
     */
    public void turnDetectiveCameraOff() {
        if (ballCollisionsDetector.hasCollisionReachedToMax()) {
            gameManager.setCamera(null);
        }
    }
}
