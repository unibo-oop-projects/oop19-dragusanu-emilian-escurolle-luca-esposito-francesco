package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.screens.PlayScreen;

public class Life implements Obstacles{

	public Life(PlayScreen playscreen, float x, float y, MapObject cObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, cObject);
		typeDef.setEntity(3);
	}

}
