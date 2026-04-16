package src.gameobjects;

// Imports:
import danogl.GameObject;
import danogl.collisions.GameObjectCollection;
import danogl.gui.rendering.TextRenderable;
import danogl.util.Counter;
import danogl.util.Vector2;
import java.awt.*;

/**
 * Textual representation object of how many strikes are left in the game
 */
public class NumericLifeCounter extends GameObject {


    // Fields
    private final Counter livesCounter;
    private final TextRenderable textRenderable;

    /**
     * Constructs a new GameObject instance.
     * The constructor of the textual representation object of how many strikes are left in the game.
     *
     * @param livesCounter          the counter of how many lives are left right now.
     * @param topLeftCorner         the top left corner of the position of the text object
     * @param dimensions            the size of the text object
     * @param gameObjectCollection  the collection of all game objects currently in the game
     */
    public NumericLifeCounter(Counter livesCounter, Vector2 topLeftCorner, Vector2 dimensions,
                              GameObjectCollection gameObjectCollection) {
        super(topLeftCorner, dimensions, null);
        this.livesCounter = livesCounter;

        textRenderable = getTextRenderable();
    }

    /**
     * It sets the string value of the text object to the number of current lives left.
     * @param deltaTime  unused
     */
    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        int numOfLives = livesCounter.value();
        textRenderable.setString(String.valueOf(numOfLives));

        // Sets text color
        if ((numOfLives == 3) || (numOfLives == 4)) {
            textRenderable.setColor(new Color(0, 176, 80));
        } else if (numOfLives == 2) {
            textRenderable.setColor(Color.yellow);
        } else if (numOfLives == 1) {
            textRenderable.setColor(Color.red);
        }
    }

    /**
     * Renders the text representing the number of lives remained
     * @return the rendered text
     */
    private TextRenderable getTextRenderable() {

        String lives = Integer.toString(livesCounter.value());
        TextRenderable textRenderable = new TextRenderable(lives, "Heebo Black");
        this.renderer().setRenderable(textRenderable);
        return textRenderable;
    }
}
