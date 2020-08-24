package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.systemLife.LifeImpl;

public class Thorn implements Obstacles{
	private LifeImpl life;
	Obstacles obstacle;
	private Fixture fixture;
	
	public Thorn(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1,6);
		life = new LifeImpl(playscreen); 
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.THORN_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		typeDef.setCategoryFilter(Manager.THORN_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
		
	}

	@Override
	public void onCollide(Ball ball) {
		
		
		Gdx.app.log("Thorn","Touched");
		life.lessLife();
	}

}
