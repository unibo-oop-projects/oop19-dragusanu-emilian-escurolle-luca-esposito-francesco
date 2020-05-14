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
	private boolean isDestroyed;
	
	protected static final float RADIUS = 6 / Manager.PPM;
	
	public Entity (final PlayScreen playscreen, final float x, final float y) {
		this.playscreen = playscreen;
        this.world = playscreen.getWorld();
        this.placement = new Vector2(x, y);
        //toDestroy = false;
        isDestroyed = false;
        setEntity();
	}
	
	public Entity(final PlayScreen playscreen, final float x, final float y, final MapObject object) {
		this.playscreen = playscreen;
        this.world = playscreen.getWorld();
        this.placement = new Vector2(x, y);
        this.object = object;
        //toDestroy = false;
        isDestroyed = false;
        setEntity();
    }

	
	public abstract void setEntity();
	
	public PlayScreen getPlayScreen(){
        return playscreen;
    }
	
	public Body getBody(){
		return body;
	}
	
	public World getWorld(){
		return world;
	}
	
	public MapObject getObject(){
		return object;
	}
	
	public Vector2 getPlacement() {
		return placement;
	}
	
	public void destroyEntity() {
		world.destroyBody(body);
		destroy();
	}
	
	public void destroy() {
		isDestroyed=true;
	}
	
}
