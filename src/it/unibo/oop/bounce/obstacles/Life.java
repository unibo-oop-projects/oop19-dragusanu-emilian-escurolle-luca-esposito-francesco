package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Life implements Obstacles{
	
	private Fixture fixture;

	public Life(PlayScreen playscreen, float x, float y, MapObject pObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, pObject);
		typeDef.setEntity(2,8);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.LIFE_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		typeDef.setCategoryFilter(Manager.LIFE_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
	}

	@Override
	public void onCollide(Ball ball) {
		// TODO Auto-generated method stub
		
	}


}
