package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Deflater implements Obstacles{
	
	private Fixture fixture;

	public Deflater(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1,12);
		typeDef.setCategoryFilter(Manager.DEFLATER_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.DEFLATER_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
	}

	@Override
	public void onCollide(Ball userData) {
		// TODO Auto-generated method stub
		
	}

}
