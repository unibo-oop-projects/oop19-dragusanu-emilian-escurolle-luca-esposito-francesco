package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;


public class Ring implements Obstacles {
	private final Hud hud;
	private Fixture fixture;
	private final TypeDefinerImpl typeDef;
	private World world;
	public boolean touched = false;
	private static final int RING = 16;
	private final Body body;

	public Ring(PlayScreen playscreen, float x, float y, MapObject rObject) {
		typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1, 7);
		typeDef.setCategoryFilter(Manager.RING_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
        typeDef.getBody().setActive(false);
        body=typeDef.getBody();
        this.world = playscreen.getWorld();
        //fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.RING_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		hud = playscreen.getHud();
	}

	@Override
	public void onCollide(final Ball ball) {
		Gdx.app.log("Ring", "Touched");
		touched=true;
		//typeDef.cell().setTile(typeDef.getTileSet().getTile(RING));
		//typeDef.getWorld().destroyBody(body);
		//typeDef.getBody().setActive(false);
		
	}
	
	public void isTouched(boolean touched) {
		if (touched) {
			typeDef.getBody().setActive(false);
		}
	}
	
}
