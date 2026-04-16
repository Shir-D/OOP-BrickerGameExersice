package src.brick_strategies;

// Imports:
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.Sound;
import danogl.gui.SoundReader;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.BrickerGameManager;
import src.gameobjects.MockBall;

/**
 * Represents the strategy of adding some Pucks / MockBalls to the game when the brick is hit
 */
public class PucksStrategy implements CollisionStrategy {

    // Fields:
    private final ImageReader imageReader;
    private final SoundReader soundReader;
    private final GameObjectCollection gameObjects;
    private final BasicStrategy basicStrategy;

    /**
     * Constructor for the PuckStrategy
     *
     * @param basicStrategy           Each brick has the basic strategy
     * @param imageReader             An object used to read images from the disc and render them.
     *                                Used for setting the MockBall image.
     * @param soundReader             An object used to read sound files from the disc and render them.
     *                                Used for setting the MockBall collision sound.
     * @param gameObjectsCollection   All game objects collection
     */
    public PucksStrategy(BasicStrategy basicStrategy, ImageReader imageReader, SoundReader soundReader,
                         GameObjectCollection gameObjectsCollection) {

        this.basicStrategy = basicStrategy;
        this.imageReader = imageReader;
        this.soundReader = soundReader;
        gameObjects = gameObjectsCollection;
    }

    /**
     * Activates the brick strategies when hit
     * @param collidedObj    the object that was collided (the brick)
     * @param colliderObj    the object that collided with the brick
     * @param bricksCounter  counts bricks remain in the game
     */
    @Override
    public void onCollision(GameObject collidedObj, GameObject colliderObj, Counter bricksCounter) {

        basicStrategy.onCollision(collidedObj, colliderObj, bricksCounter);
        createPuck(collidedObj);
    }

    /**
     * Creates the Pucks / MockBalls that is getting out of the brick
     * @param collidedBrick the brick that was hit
     */
    private void createPuck(GameObject collidedBrick) {

        // Gets the brick dimensions and position in order to set the Puck's radius and initial position
        Vector2 brickCenter = collidedBrick.getCenter();
        float puckRadius = BrickerGameManager.getBrickWidth() / 3;

        // Sets the Puck / MockBall image and sound of collision
        Renderable puckImage = imageReader.readImage("assets/mockBall.png", true);
        Sound collisionSound = soundReader.readSound("assets/blop_cut_silenced.wav");

        // Creates one Puck / MockBall
        MockBall puck = new MockBall(
                Vector2.ZERO,
                new Vector2(puckRadius, puckRadius),
                puckImage,
                collisionSound
        );
            puck.setBallVelocity();
            puck.setCenter(brickCenter);
            gameObjects.addGameObject(puck);
        }
}
