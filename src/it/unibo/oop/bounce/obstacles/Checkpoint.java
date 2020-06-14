package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Checkpoint implements Obstacles {
	private float x;
	private float y;
	public Checkpoint(PlayScreen playscreen, float x, float y, MapObject pObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, pObject);
		typeDef.setEntity(2);
		this.x=x;
		this.y=y;
		
		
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

