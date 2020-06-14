package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.screens.PlayScreen;

public class Pumper implements Obstacles{

	public Pumper(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1);
	}

	@Override
	public void onCollide(Ball userData) {
		// TODO Auto-generated method stub
		
	}

}
