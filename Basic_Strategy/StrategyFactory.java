package src.brick_strategies;

// Imports:
import danogl.GameManager;
import danogl.collisions.GameObjectCollection;
import danogl.gui.ImageReader;
import danogl.gui.SoundReader;
import danogl.util.Counter;
import src.gameobjects.Ball;
import src.gameobjects.GraphicLifeCounter;

/**
 * Strategies factory.
 * Used for defining the brick's strategies
 */
public class StrategyFactory {

    /**
     * Defines and creates the brick's strategies array
     *
     * @param i                  random number taken from 0 to 5 to choose the brick's strategy
     * @param gameObjects        game objects collection
     * @param imageReader        An object used to read images from the disc and render them.
     *                           Used for setting the images.
     * @param soundReader        An object used to read sound files from the disc and render them.
     *                           Used for setting the collision sound.
     * @param botPaddlesCounter  Counter to count how many BotPaddle are in the game
     * @param botPaddleLives     Counter to count the lives the BotPaddle has
     * @param ball               The ball object
     * @param gameManager        Used for changing the camera
     * @param graphicLifeCounter The graphic life counter.
     *                           Used for adding the FallingHeart to the life hearts, if needed
     * @param livesCounter       The lives counter of the game. Represents the remaining lives' number
     * @return the brick's strategies array
     */
    public CollisionStrategy[] createStrategies(int i, GameObjectCollection gameObjects, ImageReader imageReader,
                                                SoundReader soundReader, Counter botPaddlesCounter,
                                                Counter botPaddleLives, Ball ball,
                                                GameManager gameManager, GraphicLifeCounter graphicLifeCounter,
                                                Counter livesCounter) {

        CollisionStrategy[] strategies = new CollisionStrategy[]{};
        BasicStrategy basicStrategy = new BasicStrategy(gameObjects);

        switch (i) {
            case 0:
                strategies = new CollisionStrategy[]{basicStrategy};
                break;

            case 1:
                strategies = new CollisionStrategy[]{
                        new PucksStrategy(
                                basicStrategy,
                                imageReader,
                                soundReader,
                                gameObjects
                        )};
                break;

            case 2:
                strategies = new CollisionStrategy[]{
                        new AnotherPaddleStrategy(
                                basicStrategy,
                                imageReader,
                                gameObjects,
                                botPaddlesCounter,
                                botPaddleLives
                        )};
                break;

            case 3:
                strategies = new CollisionStrategy[]{
                        new CameraChangeStrategy(
                                basicStrategy,
                                gameObjects,
                                ball,
                                gameManager
                        )};
                break;

            case 4:
                strategies = new CollisionStrategy[]{
                        new ReturnLifeStrategy(
                                basicStrategy,
                                imageReader,
                                gameObjects,
                                graphicLifeCounter,
                                livesCounter
                        )};
                break;

            case 5:

                DoubleBehaviorStrategy doubleBehaviorStrategy = new DoubleBehaviorStrategy(
                        this, gameObjects, imageReader,
                        soundReader, botPaddlesCounter,
                        botPaddleLives, ball,
                        gameManager, graphicLifeCounter,
                        livesCounter
                );

                strategies = doubleBehaviorStrategy.getStrategies();

                break;


        }
        return strategies;
    }
}


