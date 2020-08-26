package it.unibo.oop.bounce.obstacles;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;

import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.manager.State;
import it.unibo.oop.bounce.screens.PlayScreen;



public class HalfBlock implements Obstacles  {
	 
	//private final TiledMap map;
	private Fixture fixture;
	
	private final Hud hud;
	
	
	public HalfBlock(PlayScreen playscreen, float x, float y, MapObject rObject) {
//		
		final TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(2, 14);
		typeDef.setCategoryFilter(Manager.BLOCK_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.BLOCK_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		
//		super(playscreen, x, y, rObject);
//		//setEntity();
//        //final TiledMap map = playscreen.getMap();
//        getFixture().setUserData(this);
//        //assetManager = GameManager.instance.getAssetManager();
		hud = playscreen.getHud();
//        
	}


	@Override
	public void onCollide(final Ball ball) {
		if (ball.getState()==State.FALLING) {
			this.fixture.setRestitution(0.2f);
		}
		//hud.lessRings();
		//Gdx.app.log("my app", "Pressed");
		
	}



//	@Override
//	public void setEntity() {
//		final Rectangle rect = ((RectangleMapObject) getObject()).getRectangle();
//        final BodyDef bdf = new BodyDef();
//        final PolygonShape shape = new PolygonShape();
//        final FixtureDef fixDef = new FixtureDef();
//		bdf.type=BodyDef.BodyType.StaticBody;
//    	bdf.position.set(rect.getX()+rect.getWidth()/2,rect.getY()+rect.getHeight()/2);
//    	body=world.createBody(bdf);
//    	shape.setAsBox(rect.getWidth()/2, rect.getHeight()/2);
//    	fixDef.shape=shape;
//    	fixture=body.createFixture(fixDef);
//		
//	}
//	public Fixture getFixture() {
//		return fixture;
//	}
//	public TiledMap getMap() {
//		return map;
//	}

}
