package src.gameobjects;

// Imports
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.rendering.Renderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import static danogl.collisions.Layer.UI;

/**
 * The graphic representation of lives counter
 */
public class GraphicLifeCounter extends GameObject  {

    // Fields:
    private static final int MAX_HEARTS = 4;
    private final Vector2 topLeftCorner;
    private final Vector2 dimensions;
    private final Counter livesCounter;
    private final Renderable renderable;
    private final GameObjectCollection gameObjects;
    private int currentNumOfHearts = 0;
    private final GameObject[] heartsContainer;

    /**
     * Construct a new GameObject instance.
     * This is the constructor for the graphic lives counter.
     * It creates a 0x0 sized object (to be able to call its update method in game),
     * Creates numOfLives hearts, and adds them to the game.
     *
     * @param widgetTopLeftCorner    The top left corner of the left most heart
     * @param widgetDimensions       The dimension of each heart
     * @param livesCounter           The counter which holds current lives count
     * @param widgetRenderable       The image renderable of the hearts
     * @param gameObjectsCollection  The collection of all game objects currently in the game.
     *                               Used for adding the life hearts to it
     * @param numOfLives             Current number of lives
     */
    public GraphicLifeCounter(Vector2 widgetTopLeftCorner, Vector2 widgetDimensions, Counter livesCounter,
                              Renderable widgetRenderable, GameObjectCollection gameObjectsCollection,
                              int numOfLives) {

        super(Vector2.ZERO, Vector2.ZERO, null);

        topLeftCorner = widgetTopLeftCorner;
        dimensions = widgetDimensions;
        this.livesCounter = livesCounter;
        renderable = widgetRenderable;
        this.gameObjects = gameObjectsCollection;

        // Creates an array to hold all life hearts
        heartsContainer = new GameObject[numOfLives + 1];

        // Creates numOfLives life hearts
        for (int i = 0; i < numOfLives; i++) {
            addHeart();
        }
    }

    /**
     * This method is overwritten from GameObject
     * It removes life hearts from the screen if there are more life hearts than there are lives left
     * @param deltaTime Unused
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        if ( currentNumOfHearts > livesCounter.value()) {
            gameObjects.removeGameObject(heartsContainer[currentNumOfHearts - 1], UI);
            currentNumOfHearts--;
        }

        if (currentNumOfHearts < livesCounter.value()) {
            addHeart();
        }
    }

    /**
     * Adds a life heart to the game
     */
    public void addHeart() {

        // If there are no more than MAX_HEARTS (4) lives in the game
        if (currentNumOfHearts < MAX_HEARTS) {

            float moveFactor = 25; // Used for locating the hearts
            GameObject newHeart = new GameObject(
                    new Vector2(topLeftCorner.x() + (moveFactor * currentNumOfHearts), topLeftCorner.y()),
                    dimensions,
                    renderable
            );

            gameObjects.addGameObject(newHeart, UI);
            heartsContainer[currentNumOfHearts] = newHeart;
            currentNumOfHearts++;
        }
    }
}
