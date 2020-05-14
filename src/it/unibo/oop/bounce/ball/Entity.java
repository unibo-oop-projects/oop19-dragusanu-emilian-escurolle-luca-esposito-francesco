package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.maps.MapObject;

import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.manager.Manager;

public abstract class Entity {
	
	private World world;
	private PlayScreen playscreen;
	
	private Body body;
	private MapObject object;
	private Vector2 placement;
	
	public Entity (final PlayScreen playscreen, final float x, final float y) {
		
	}

}
