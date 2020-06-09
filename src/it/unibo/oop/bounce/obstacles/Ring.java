package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.screens.PlayScreen;

public class Ring {

	public Ring(PlayScreen playscreen, float x, float y, MapObject eObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, eObject);
		typeDef.setEntity(3);
	}

}
