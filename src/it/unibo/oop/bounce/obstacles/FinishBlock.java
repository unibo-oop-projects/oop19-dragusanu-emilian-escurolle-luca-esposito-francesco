package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.screens.WinScreen;

public class FinishBlock  implements Obstacles{
	final Bounce game = new Bounce();
	private  Fixture fixture;
	
	public FinishBlock(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1, 9);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.FINISH_BLOCK_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		typeDef.setCategoryFilter(Manager.FINISH_BLOCK_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
	}

	@Override
	public void onCollide(Ball ball) {
		game.setScreen(new WinScreen(game));
		
	}
}
