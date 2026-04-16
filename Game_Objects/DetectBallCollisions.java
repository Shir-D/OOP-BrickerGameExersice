package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;
import src.brick_strategies.CameraChangeStrategy;

/**
 * Responsible for detecting the ball collisions since created and until reaching to 4 collisions,
 * then ask to turn off the camera
 */
public class DetectBallCollisions extends GameObject {

    // Fields:
    private final Ball ball;
    private final CameraChangeStrategy cameraChangeStrategy;
    private final int collisionsNum;
    private boolean hasCollisionReachedToMax = false;

    /**
     * Construct a new GameObject instance.
     *
     * @param topLeftCorner          Position of the object, in window coordinates (pixels)
     * @param dimensions             Width and height in window coordinates
     * @param renderable             The renderable representing the object.
     *                               Used for super's constructor
     * @param ball                   The ball object to detect
     * @param cameraChangeStrategy   The element to ask for turning off the camera
     */
    public DetectBallCollisions(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable,
                                Ball ball, CameraChangeStrategy cameraChangeStrategy) {
        super(topLeftCorner, dimensions, renderable);
        this.ball = ball;
        this.cameraChangeStrategy = cameraChangeStrategy;
        collisionsNum = this.ball.getCollisionCount();
    }

    /**
     * Checks whether the bal has reached to 4 collision since the detector had started to count.
     * If so, updates hasCollisionReachedToMax to true and asks for turning the camera off
     * @param deltaTime used in super's update method
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        int currCollisionsNum = ball.getCollisionCount();
        if (currCollisionsNum - collisionsNum >= 4) {
            hasCollisionReachedToMax = true;
            cameraChangeStrategy.turnDetectiveCameraOff();
        }
    }

    /**
     * Getter for hasCollisionReachedToMax
     * @return hasCollisionReachedToMax (true or false)
     */
    public boolean hasCollisionReachedToMax() {
        return hasCollisionReachedToMax;
    }
}
