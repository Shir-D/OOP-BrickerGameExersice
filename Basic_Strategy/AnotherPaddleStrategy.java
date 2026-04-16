package src.brick_strategies;

// Imports:
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import src.BrickerGameManager;
import src.gameobjects.BotPaddle;

/**
 * Represents the strategy of adding a BotPaddle to the game when the brick is hit
 */
public class AnotherPaddleStrategy implements CollisionStrategy {
    private static final float BOT_PADDLE_WIDTH = 100;
    private static final float BOT_PADDLE_HEIGHT = 17;
    private final BasicStrategy basicStrategy;
    private final ImageReader imageReader;
    private final GameObjectCollection gameObjects;
    private final Counter botPaddlesCounter;
    private final Counter botPaddlesLives;

    /**
     * The constructor of the Strategy object.
     *
     * @param basicStrategy       Each brick has the basic strategy
     * @param imageReader         An object used to read images from the disc and render them.
     *                            Used for setting the MockBall image.
     * @param gameObjects         All game objects collection
     * @param botPaddlesCounter   Counts how many BotPaddle are in the game (should keep the number to be one)
     * @param botPaddlesLives     Counts the lives the BotPaddle has
     */
    public AnotherPaddleStrategy(BasicStrategy basicStrategy, ImageReader imageReader, GameObjectCollection gameObjects,
                                 Counter botPaddlesCounter, Counter botPaddlesLives) {
        this.basicStrategy = basicStrategy;
        this.imageReader = imageReader;
        this.gameObjects = gameObjects;
        this.botPaddlesCounter = botPaddlesCounter;
        this.botPaddlesLives = botPaddlesLives;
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

        // If there are no BotPaddles in the game - creates one
        if (botPaddlesCounter.value() == 0) {
            createBotPaddle(BrickerGameManager.getWindowDimensions());
            botPaddlesCounter.increment();
        }

        if (botPaddlesLives.value() == 3) { // It means that previous "anotherPaddle" was removed from the game
            botPaddlesLives.reset();
            botPaddlesCounter.reset();
            createBotPaddle(BrickerGameManager.getWindowDimensions());
            botPaddlesCounter.increment();
        }
    }

    /**
     * Creates a BotPaddle
     * @param windowDimensions used for placing the BotPaddle in the middle of the window
     */
    private void createBotPaddle(Vector2 windowDimensions) {

        // Sets the BotPaddle image
        Renderable anotherPaddleImage = imageReader.readImage("assets/botGood.png", false);

        BotPaddle botPaddle = new BotPaddle(
                Vector2.ZERO,
                new Vector2(BOT_PADDLE_WIDTH, BOT_PADDLE_HEIGHT),
                anotherPaddleImage,
                BrickerGameManager.getInputListener(),
                BrickerGameManager.getWindowDimensions(),
                14,
                botPaddlesLives,
                gameObjects
        );

        // Places it in the center of the window
        botPaddle.setCenter( new Vector2(windowDimensions.x()/2, windowDimensions.y()/2));

        // Adds it to the Game's objects list
        gameObjects.addGameObject(botPaddle);
    }
}
