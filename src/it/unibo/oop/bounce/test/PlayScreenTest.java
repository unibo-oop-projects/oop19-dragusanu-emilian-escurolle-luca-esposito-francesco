package it.unibo.oop.bounce.test;

import static org.junit.Assert.assertNotNull;

import org.junit.*;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.screens.PlayScreen;


public class PlayScreenTest {
    private PlayScreen playscreen;
    private Bounce game;

    //@Before
    public void setUp() throws Exception {
        LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
        //config.disableAudio = true;
        LwjglApplication a = new LwjglApplication(new Bounce(), config);
        Gdx.app.postRunnable(new Runnable() {
            public void run() {
                game = new Bounce();
                playscreen = new PlayScreen(game);
            }
        });
    }

    @Test
    public void testIterations() {
        assertNotNull(playscreen.VEL_ITERATION);
        assertNotNull(playscreen.POS_ITERATION);

    }

//    @Test
//    public void testTimeStep() {
//        assertNotNull(playscreen.TIME_STEP);
//    }
//    
//    @Test
//    public void testUpdate() {
//        Gdx.app.postRunnable(new Runnable() {
//            public void run() {
//        assertNotNull(playscreen.getCamera());
//        assertNotNull( playscreen.getMap());
//            }
//        });
//    }
//    
//    @Test
//    public void testGetWorld() {
//        Gdx.app.postRunnable(new Runnable() {
//            public void run() {
//        assertNotNull(playscreen.getWorld());
//            }
//        });
//    }
//    
//    @Test
//    public void testGetMap() {
//        Gdx.app.postRunnable(new Runnable() {
//            public void run() {
//        assertNotNull(playscreen.getMap());
//            }
//        });
//    }
//    
//    @Test
//    public void testGetMarioController() {
//        Gdx.app.postRunnable(new Runnable() {
//            public void run() {
//        assertNotNull(playscreen.getMarioController());
//    }
//});
//    }
}