package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.screens.PlayScreen;

public class FinishBlock implements Obstacles{

	public FinishBlock(PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, y, y, rObject);
		typeDef.setEntity(1);
	}

}
