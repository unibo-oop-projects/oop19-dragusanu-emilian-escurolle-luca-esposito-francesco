package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.screens.WinScreen;

public class FinishBlock  implements Obstacles{
	final Bounce game = new Bounce();
	
	public FinishBlock(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1);
	
	}

	@Override
	public void onCollide(Ball ball) {
		game.setScreen(new WinScreen(game));
		
	}
}
