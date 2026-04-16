package src.brick_strategies;

// Imports:
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.gameobjects.FallingHeart;
import src.gameobjects.GraphicLifeCounter;

/**
 * Represents the strategy of "casting" a heart from the center of the brick when hit.
 * If the user-controlled Paddle collides with it, the heart can be added to the life hearts
 */
public class ReturnLifeStrategy implements CollisionStrategy {

    private final BasicStrategy basicStrategy;
    private final ImageReader imageReader;
    private final GameObjectCollection gameObjects;
    private final GraphicLifeCounter graphicLifeCounter;
    private final Counter livesCounter;

    /**
     * The constructor of the Strategy object.
     *
     * @param basicStrategy          Each brick has the basic strategy
     * @param imageReader            An object used to read images from the disc and render them.
     *                               Used for setting the heart image.
     * @param gameObjects            All game objects collection
     * @param graphicLifeCounter     The graphic life counter.
     *                               Used for adding the FallingHeart to the life hearts, if needed
     * @param livesCounter           The lives counter of the game. Represents the remaining lives' number
     */
    public ReturnLifeStrategy(BasicStrategy basicStrategy, ImageReader imageReader,
                              GameObjectCollection gameObjects, GraphicLifeCounter graphicLifeCounter,
                              Counter livesCounter) {

        this.basicStrategy = basicStrategy;
        this.imageReader = imageReader;
        this.gameObjects = gameObjects;
        this.graphicLifeCounter = graphicLifeCounter;
        this.livesCounter = livesCounter;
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

        // Sets the heart image
        Renderable heartImage = imageReader.readImage("assets/heart.png", true);

        // Creates a FallingHeart
        FallingHeart heart = new FallingHeart(
                Vector2.ZERO,
                new Vector2(20, 20),
                heartImage,
                gameObjects,
                this
        );

        // Places it in the middle of the brick that was hit
        Vector2 brickCenter = collidedObj.getCenter();
        heart.setCenter(brickCenter);

        // Sets its velocity
        heart.setVelocity(new Vector2(0, 100));

        // Adds it to game objects
        gameObjects.addGameObject(heart);
    }

    /**
     * Adds the FallingHeart to the life hearts, if can
     */
    public void addLifeHearts() {

        // If there are three or less heart lives
        if (livesCounter.value() <= 3) {
            livesCounter.increment();
        }
        // Adds the FallingHeart to the life hearts
        graphicLifeCounter.addHeart();
    }
}
