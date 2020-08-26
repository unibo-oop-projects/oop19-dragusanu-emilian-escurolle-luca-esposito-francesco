package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;

public class EndBlock implements Obstacles{
	//private final Hud hud;
	private PlayScreen playScreen;
	private Fixture fixture;

	public EndBlock(final PlayScreen playscreen, final float x, final float y, final MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1, 13);
		typeDef.setCategoryFilter(Manager.END_BLOCK_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.END_BLOCK_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		//hud = playscreen.getHud();
		playScreen = playscreen;
	}

	@Override
	public void onCollide(final Ball ball) {
		// bisogna richiamare la funzione per endgame

	}


}
