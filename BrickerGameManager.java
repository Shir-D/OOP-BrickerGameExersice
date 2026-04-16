package src;

// Imports:
import danogl.components.CoordinateSpace;
import src.brick_strategies.*;
import src.gameobjects.*;
import danogl.GameManager;
import danogl.GameObject;
import danogl.gui.*;
import danogl.gui.rendering.RectangleRenderable;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.Random;
import static danogl.collisions.Layer.BACKGROUND;
import static danogl.collisions.Layer.UI;

/**
 * The brick game
 */
public class BrickerGameManager extends GameManager {

    // Constants:
    public static float BORDER_WIDTH = 1;
    private static final Renderable BORDER_RENDERABLE =
            new RectangleRenderable(new Color(255, 255, 255));
    private static final float BALL_RADIUS = 20;
    private static final float BALL_SPEED = 300;
    private static final float PADDLE_HEIGHT = 20;
    private static final float PADDLE_WIDTH = 200;
    private static final float BRICK_HEIGHT = 18;
    private static final float BRICK_WIDTH = 90;
    private static final float HEART_SIZE = 20;
    private static final int BRICKS_TABLE_ROWS = 8;
    private static final int BRICKS_TABLE_COLS = 7;
    private static final int INITIAL_LIVES_NUM = 3;
    private static final int RUNS_OUT_OF_LIVES = 0;

    // Fields:
    private static Vector2 windowDimensions;
    private WindowController windowController;
    private static UserInputListener inputListener;
    private Ball ball;
    private final Counter bricksCounter = new Counter();
    private final Counter livesCounter = new Counter();
    private final static Counter botPaddlesCounter = new Counter();
    private final Counter botPaddleLives = new Counter();
    private NumericLifeCounter numericLifeCounter;
    private GraphicLifeCounter graphicLifeCounter;



    /**
     * This is the constructor of a brick game, which calls its super (GameManager)'s constructor
     * @param windowTitle       the title of the window
     * @param windowDimensions  a 2d vector representing the height and width of the window
     */
    public BrickerGameManager(String windowTitle,
                              Vector2 windowDimensions) {
        super(windowTitle, windowDimensions);
    }

    /**
     * This method initializes a new game.
     * It creates all game objects, sets their values and initial positions and allow the start of a game.
     * @param imageReader        an object used to read images from the disc and render them.
     * @param soundReader        an object used to read sound files from the disc and render them.
     * @param inputListener      a listener capable of reading user keyboard inputs
     * @param windowController   a controller used to control the window and its attributes
     */
    @Override
    public void initializeGame(ImageReader imageReader,
                               SoundReader soundReader,
                               UserInputListener inputListener,
                               WindowController windowController) {

        // Initializations
        super.initializeGame(imageReader, soundReader, inputListener, windowController);

        this.windowController = windowController;
        BrickerGameManager.inputListener = inputListener;
        windowController.setTargetFramerate(80);
        windowDimensions = windowController.getWindowDimensions();

        // Sets background
        setBackground(imageReader);

        // Resets objects' counters
        resetsCounters();

        // Creates NumericLifeCounter and GraphicLifeCounter
        createNumericLifeCounter();
        createGraphicLifeCounter(imageReader);

        // Creates ball
        createBall(imageReader, soundReader);

        // Creates paddle
        createPaddle(imageReader);

        // Creates sides boundaries
        createBoundaries(windowDimensions);

        // Creates bricks
        createBricks(imageReader, soundReader);

    }



    /**
     * Sets the background
     * @param imageReader   an object used to read images from the disc and render them.
     *                      Used for setting the background image.
     */
    private void setBackground(ImageReader imageReader) {

        // Sets background image
        Renderable backgroundImage = imageReader.readImage("assets/DARK_BG2_small.jpeg", false);
        GameObject background = new GameObject(Vector2.ZERO, windowDimensions, backgroundImage);

        // Places it
        background.setCenter(windowDimensions.mult(0.5F));
        background.setCoordinateSpace(CoordinateSpace.CAMERA_COORDINATES);

        // Adds it to the Game's objects list
        gameObjects().addGameObject(background, BACKGROUND);

    }

    /**
     * Creates a NumericLifeCounter
     */
    private void createNumericLifeCounter() {

        // Creates it
        numericLifeCounter = new NumericLifeCounter(
                livesCounter,
                new Vector2(20, windowDimensions.y()-30),
                new Vector2(17, 17),
                gameObjects()
        );

        // Adds it to the Game's objects list
        gameObjects().addGameObject(numericLifeCounter, UI);
    }

    /**
     * Creates a GraphicLifeCounter
     * @param imageReader   an object used to read images from the disc and render them.
     *                      Used for setting the heart image.
     */
    private void createGraphicLifeCounter(ImageReader imageReader) {

        // Sets the heart image
        Renderable heartImage = imageReader.readImage("assets/heart.png", true);

        // Creates the GraphicLifeCounter
        graphicLifeCounter = new GraphicLifeCounter(
                new Vector2(40, windowDimensions.y()-30),
                new Vector2(HEART_SIZE, HEART_SIZE),
                livesCounter,
                heartImage,
                gameObjects(),
                livesCounter.value()
        );

        // Adds it to the Game's objects list
        gameObjects().addGameObject(graphicLifeCounter, UI);
    }

    /**
     * Creates the ball
     * @param imageReader an object used to read images from the disc and render them.
     *                    Used for setting the ball image.
     * @param soundReader an object used to read sound files from the disc and render them.
     *                    Used for setting the ball collision sound.
     */
    private void createBall(ImageReader imageReader, SoundReader soundReader) {

        // Sets the ball image and sound of collision
        Renderable ballImage = imageReader.readImage("assets/ball.png", true);
        Sound collisionSound = soundReader.readSound("assets/blop_cut_silenced.wav");

        // Creates the ball
        ball = new Ball(
                Vector2.ZERO,
                new Vector2(BALL_RADIUS, BALL_RADIUS),
                ballImage,
                collisionSound
        );

        // Sets velocity and position
        ball.setBallVelocity();
        resetBallPosition();

        // Adds it to the Game's objects list
        gameObjects().addGameObject(ball);
    }

    /**
     * Creates the paddle
     * @param imageReader an object used to read images from the disc and render them.
     *                    Used for setting the paddle image.
     */
    private void createPaddle(ImageReader imageReader) {

        // Sets the paddle image
        Renderable paddleImage = imageReader.readImage("assets/paddle.png", false);

        // Creates the paddle
        GameObject paddle = new Paddle(
                                        Vector2.ZERO,
                                        new Vector2(PADDLE_WIDTH, PADDLE_HEIGHT),
                                        paddleImage,
                                        inputListener,
                                        windowDimensions,
                                        14
        );

        // Places it in the middle of the window
        paddle.setCenter( new Vector2(windowDimensions.x()/2, windowDimensions.y()-50));

        // Adds it to the Game's objects list
        gameObjects().addGameObject(paddle);
    }

    /**
     * Creates boundaries
     * @param windowDimensions a 2d vector representing the height and width of the window
     *                         Used for setting the bounds properly
     */
    private void createBoundaries(Vector2 windowDimensions) {

        // Left
        gameObjects().addGameObject(
                new GameObject(
                        Vector2.ZERO,
                        new Vector2(BORDER_WIDTH, windowDimensions.y()),
                        BORDER_RENDERABLE)
        );

        // Right
        gameObjects().addGameObject(
                new GameObject(
                        new Vector2(windowDimensions.x()- BORDER_WIDTH, 0),
                        new Vector2(BORDER_WIDTH, windowDimensions.y()),
                        BORDER_RENDERABLE)
        );

        // Up
        gameObjects().addGameObject(
                new GameObject(
                        Vector2.ZERO,
                        new Vector2(windowDimensions.x(), BORDER_WIDTH),
                        BORDER_RENDERABLE)
        );

    }

    /**
     * Creates the bricks
     * @param imageReader an object used to read images from the disc and render them.
     *                    Used for setting the brick image.
     */
    private void createBricks(ImageReader imageReader, SoundReader soundReader) {

        // Sets a brick image
        Renderable brickImage = imageReader.readImage("assets/brick.png", false);

        // Sets its positions
        float brickXPos = windowDimensions.x()/10;
        float brickYPos = windowDimensions.y()-470;
        int moveRight = 93;
        int moveDown = 22;

        // Creates all bricks
        Brick[][] bricksTable = new Brick[BRICKS_TABLE_ROWS][BRICKS_TABLE_COLS];
        for (int i = 0; i < BRICKS_TABLE_ROWS; i++) {
            for (int j = 0; j < BRICKS_TABLE_COLS; j++) {

                CollisionStrategy[] strategies = defineStrategies(imageReader, soundReader);

                bricksTable[i][j] = new Brick(
                        Vector2.ZERO,
                        new Vector2(BRICK_WIDTH, BRICK_HEIGHT),
                        brickImage,
                        strategies,
                        bricksCounter
                );

                // Places each brick
                bricksTable[i][j].setCenter(new Vector2(brickXPos + j*moveRight, brickYPos + i*moveDown));

                // Adds each brick to the Game's objects list
                gameObjects().addGameObject(bricksTable[i][j]);
            }
        }
    }

    /**
     * Defines strategy for a brick, using a Factory and a random int that defines what strategy the brick gets
     * @param imageReader an object used to read images from the disc and render them.
     *                    Used for setting the FallingHeart image.
     * @param soundReader an object used to read sound files from the disc and render them.
     *                    Used for the pucks collision sound.
     * @return an array of strategies for the brick to activates whenever it's being hit
     */
    private CollisionStrategy[] defineStrategies(ImageReader imageReader, SoundReader soundReader) {

        StrategyFactory strategiesFactory = new StrategyFactory();
        Random rand = new Random();
        int randomNum = rand.nextInt(6);

        return strategiesFactory.createStrategies(
                randomNum,
                gameObjects(),
                imageReader,
                soundReader,
                botPaddlesCounter,
                botPaddleLives,
                ball,
                this,
                graphicLifeCounter,
                livesCounter
        );
    }

    /**
     * Resets all counters in the game
     */
    private void resetsCounters() {

        // Resets brick counter
        bricksCounter.reset();
        bricksCounter.increaseBy(BRICKS_TABLE_COLS*BRICKS_TABLE_ROWS);

        // Resets lives counter
        livesCounter.reset();
        livesCounter.increaseBy(INITIAL_LIVES_NUM);

        // Resets BotPaddle counters
        botPaddlesCounter.reset();
        botPaddleLives.reset();
    }

    /**
     * This method overrides the GameManager update method.
     * It checks for game status, and triggers a new game popup.
     * @param deltaTime used in the super's update method
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        checkForObjectsPositions();

        // Updates life counters
        numericLifeCounter.update(deltaTime);
        graphicLifeCounter.update(deltaTime);

        checkBallDetector(deltaTime);

        checkForGameEnd();

    }

    /**
     * Checks if any of the moving game objects is out of bounds
     */
    private void checkForObjectsPositions() {

        checkBall();
        checksPucksAndFallingHeartsPositions();
    }

    /**
     * Checks if the ball is out of bounds
     */
    private void checkBall() {

        // If the ball goes beyond the lower boundary -> it's a disqualification -> decreases livesCounter
        float ballHeight = ball.getCenter().y();
        if(ballHeight > windowDimensions.y()) {
            livesCounter.decrement();
            resetBallPosition();
        }
    }

    /**
     * Checks if the Pucks or the FallingHearts are out of bounds
     */
    private void checksPucksAndFallingHeartsPositions() {

        for (GameObject obj : gameObjects()) {
            if ((obj instanceof MockBall) || (obj instanceof FallingHeart)) {
                float objHeight = obj.getCenter().y();

                // If it goes beyond the lower boundary -> removes it from game objects
                if(objHeight > windowDimensions.y()) {
                    gameObjects().removeGameObject(obj);
                }
            }
        }
    }

    /**
     * Updates the DetectBallCollisions, if exists
     * @param deltaTime used in the DetectBallCollisions's update method
     */
    private void checkBallDetector(float deltaTime) {

        for (GameObject obj : gameObjects()) {
            if (obj instanceof DetectBallCollisions) {
                obj.update(deltaTime);

                // If the camera is normal again, remove the DetectBallCollisions from game objects
                // No use for it from now on, until the next CameraChangeStrategy
                if (getCamera() == null) {
                    gameObjects().removeGameObject(obj, UI);
                }
            }
        }
    }

    /**
     * Resets the ball position to the center of the window
     */
    private void resetBallPosition() {
        ball.setCenter(windowDimensions.mult(0.5F));
    }

    /**
     * Check whether the game is over or not
     * Pops a little window if so, then resets the game or closes it
     */
    private void checkForGameEnd() {

        String userMessage = "";

        // If bricks run out OR "w" key was pressed
        if ((bricksCounter.value() <= 0) || (inputListener.isKeyPressed(KeyEvent.VK_W))) {
            userMessage = "You Won!";
        }

        // If we run out of lives
        if (livesCounter.value() <= RUNS_OUT_OF_LIVES) {
            userMessage = "You Lost!";
        }

        if(!userMessage.isEmpty()) {
            userMessage += " Play again?";
            if (windowController.openYesNoDialog(userMessage)) {
                windowController.resetGame();
            }
            else {
                windowController.closeWindow();
            }
        }
    }

    /**
     * Getter for BRICK_WIDTH
     * @return BRICK_WIDTH
     */
    public static float getBrickWidth() {
        return BRICK_WIDTH;
    }

    /**
     * Getter for BALL_SPEED
     * @return BALL_SPEED
     */
    public static float getBallSpeed() {
        return BALL_SPEED;
    }

    /**
     * Getter for the window dimensions
     * @return windowDimensions
     */
    public static Vector2 getWindowDimensions() {
        return windowDimensions;
    }

    /**
     * Getter for the inputListener
     * @return inputListener
     */
    public static UserInputListener getInputListener() {
        return inputListener;
    }

    /**
     * The main driver of the program
     * @param args - Unused
     */
    public static void main(String[] args) {

        // Creates a new window and runs the game
        new BrickerGameManager("Bricker", new Vector2(700, 500)).run();
    }
}