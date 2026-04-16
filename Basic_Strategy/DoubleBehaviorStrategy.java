package src.brick_strategies;

// Imports:
import danogl.GameManager;
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.SoundReader;
import danogl.util.Counter;
import src.gameobjects.Ball;
import src.gameobjects.GraphicLifeCounter;
import java.util.Random;

/**
 * Represents the strategy of Double Behavior. When the brick is hit, it can activate multiple types of strategies
 * according to the strategies that was drawn
 */
public class DoubleBehaviorStrategy implements CollisionStrategy {

    // Fields:
    private final CollisionStrategy[] strategies;
    private final StrategyFactory factory;
    private final GameObjectCollection gameObjects;
    private final ImageReader imageReader;
    private final SoundReader soundReader;
    private final Counter botPaddlesCounter;
    private final Counter botPaddleLives;
    private final Ball ball;
    private final GameManager gameManager;
    private final GraphicLifeCounter graphicLifeCounter;
    private final Counter livesCounter;

    /**
     * All parameters are used only when the factory is being called again
     * @param factory   Strategies factory
     */
    public DoubleBehaviorStrategy(StrategyFactory factory, GameObjectCollection gameObjects, ImageReader imageReader,
                                  SoundReader soundReader, Counter botPaddlesCounter,
                                  Counter botPaddleLives, Ball ball,
                                  GameManager gameManager, GraphicLifeCounter graphicLifeCounter,
                                  Counter livesCounter) {
        this.factory = factory;
        this.gameObjects = gameObjects;
        this.imageReader = imageReader;
        this.soundReader = soundReader;
        this.botPaddlesCounter = botPaddlesCounter;
        this.botPaddleLives = botPaddleLives;
        this.ball = ball;
        this.gameManager = gameManager;
        this.graphicLifeCounter = graphicLifeCounter;
        this.livesCounter = livesCounter;

        int[] numbersRepresentingStrategies = drawBehaviors();
        strategies = new CollisionStrategy[numbersRepresentingStrategies.length];
        createMatchingStrategyArray(numbersRepresentingStrategies);
    }


    /**
     * Draws numbers that represent behaviors / strategies according to the given instructions.
     * @return an array of those numbers
     */
    private int[] drawBehaviors() {

        boolean hasDoubleBehaviorAgain = false;
        Random rand = new Random();

        // Draws a special behavior
        int randomNum1 = rand.nextInt(1,6);

        int randomNum2 = -1, randomNum3 = -1, randomNum4 = -1, randomNum5 = -1, randomNum6 = -1;

        if (randomNum1 == 5) { // Double behavior was chosen again (2nd time)
            hasDoubleBehaviorAgain = true;
            randomNum2 = rand.nextInt(1,5); // Draws special behavior
            randomNum3 = rand.nextInt(0,5); // Draws normal behavior
        }

        if (hasDoubleBehaviorAgain) {
            randomNum4 = rand.nextInt(0,5); // Draws normal behavior, except DoubleBehavior
        }

        else {
            randomNum4 = rand.nextInt(0,6); // Draws normal behavior, including DoubleBehavior
        }

        if (randomNum4 == 5) { // Double behavior was chosen again (2nd time)
            randomNum5 = rand.nextInt(1,5); // Draws special behavior, except DoubleBehavior
            randomNum6 = rand.nextInt(0,5); // Draws normal behavior, except DoubleBehavior
        }

        return new int[] {randomNum1, randomNum2, randomNum3, randomNum4, randomNum5, randomNum6};
    }

    /**
     * Gets a number array. The numbers represent the strategies the brick should have.
     * Creates the matching strategies array
     * @param numbersRepresentingStrategies    number array. They represent the strategies the brick should have
     */
    private void createMatchingStrategyArray(int[] numbersRepresentingStrategies) {
        for (int i = 0; i < numbersRepresentingStrategies.length; i++){
            if (0 <= numbersRepresentingStrategies[i]) {

                CollisionStrategy[] tempStrategies = factory.createStrategies(numbersRepresentingStrategies[i],
                        gameObjects, imageReader,
                        soundReader, botPaddlesCounter,
                        botPaddleLives, ball,
                        gameManager, graphicLifeCounter,
                        livesCounter
                );

                strategies[i] = tempStrategies[0];
            }

            else {
                strategies[i] = null;
            }
        }
    }

    /**
     * Activates the brick strategies when hit
     * @param collidedObj    the object that was collided (the brick)
     * @param colliderObj    the object that collided with the brick
     * @param bricksCounter  counts bricks remain in the game
     */
    @Override
    public void onCollision(GameObject collidedObj, GameObject colliderObj, Counter bricksCounter) {

        for (CollisionStrategy strategy : strategies) {
            if (strategy != null) {
                strategy.onCollision(collidedObj, colliderObj, bricksCounter);
            }
        }
    }

    /**
     * Getter for strategies array
     * @return strategies array
     */
    public CollisionStrategy[] getStrategies() {
        return strategies;
    }
}
