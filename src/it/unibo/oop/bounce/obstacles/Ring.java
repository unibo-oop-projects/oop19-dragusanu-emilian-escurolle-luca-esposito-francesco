package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Ring implements Obstacles {
	private final Hud hud;
	private TypeDefinerImpl typeDef;
	private Fixture fixture;

	public Ring(PlayScreen playscreen, float x, float y, MapObject rObject) {
		typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1, 7);
		typeDef.setCategoryFilter(Manager.RING_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.RING_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		hud = playscreen.getHud();
	}

	@Override
	public void onCollide(final Ball ball) {
		hud.lessRings();
		typeDef.getBody().destroyFixture(fixture);

	}

}
