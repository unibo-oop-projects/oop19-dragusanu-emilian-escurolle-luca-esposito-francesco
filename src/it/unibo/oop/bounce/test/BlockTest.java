package it.unibo.oop.bounce.test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import it.unibo.oop.bounce.obstacles.Block;
import it.unibo.oop.bounce.ball.BallImpl;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.screens.PlayScreen;

public class BlockTest {
	private Bounce game;
	private Block block;
	private float x = 10;
	private float y = 10;
	private PlayScreen ps;
	
	@Before
    public void setUp() throws Exception {
        LwjglApplicationConfiguration conf = new LwjglApplicationConfiguration();
        LwjglApplication app = new LwjglApplication(new Bounce(), conf);
        Gdx.app.postRunnable(new Runnable() {
            public void run() {
                game = new Bounce();
                ps = new PlayScreen(game);
                block = new Block(ps, x, y, rObject);
            }
        });
    
	}
}

