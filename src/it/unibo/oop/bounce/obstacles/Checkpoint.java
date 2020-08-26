package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Checkpoint implements Obstacles {
	private float x;
	private float y;
	private Fixture fixture;
	
	public Checkpoint(PlayScreen playscreen, float x, float y, MapObject pObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, pObject);
		typeDef.setEntity(2,5);
		this.x=x;
		this.y=y;
		typeDef.setCategoryFilter(Manager.CHECKPOINT_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.CHECKPOINT_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		
		
	}
	public float getX(Checkpoint checkpoint) {
		return checkpoint.x;
	}
	public float getY(Checkpoint checkpoint) {
		return checkpoint.y;
	}

	@Override
	public void onCollide(Ball ball) {
		ball.setRespawnX(x);
		ball.setRespawnY(y);
		
	}


}

