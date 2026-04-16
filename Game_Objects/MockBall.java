package src.gameobjects;

// Imports:
import danogl.gui.Sound;
import danogl.gui.rendering.Renderable;
import danogl.util.Vector2;

/**
 * Represents a MockBall / Puck / WhiteBall (there are many name to the same object) in the game.
 * Mainly used for distinguishing between the main ball to the pucks
 */
public class MockBall extends Ball {
    /**
     * Construct a new GameObject instance.
     * This is the ball object constructor. It uses it's super's constructor and saves the sound file.
     *
     * @param topLeftCorner  position of the top left corner of the MockBall in the window.
     * @param dimensions     the dimensions of the MockBall
     * @param renderable     the image object of the ball
     * @param collisionSound the sound file object of the MockBall's collision.
     */
    public MockBall(Vector2 topLeftCorner, Vector2 dimensions, Renderable renderable, Sound collisionSound) {
        super(topLeftCorner, dimensions, renderable, collisionSound);
    }
}
