package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Checkpoint implements Obstacles {

	public Checkpoint(PlayScreen playscreen, float x, float y, MapObject pObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, pObject);
		typeDef.setEntity(2);
		
		
	}
	public float getX(TypeDefinerImpl typeDef) {
		return typeDef.getPlacement().x;
	}
	public float getY(TypeDefinerImpl typeDef) {
		return typeDef.getPlacement().y;
	}

	@Override
	public void onCollide(Ball userData) {
		// TODO Auto-generated method stub
		
	}

}
