package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.screens.PlayScreen;



public class Block implements Obstacles  {
	 
	//private final TiledMap map;
	private Fixture fixture;
	
	
	
	public Block(PlayScreen playscreen, float x, float y, MapObject rObject) {
//		
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, y, y, rObject);
		typeDef.setEntity(1);
//		super(playscreen, x, y, rObject);
//		//setEntity();
//        //final TiledMap map = playscreen.getMap();
//        getFixture().setUserData(this);
//        //assetManager = GameManager.instance.getAssetManager();
//        
	}



	@Override
	public void onCollide(Ball userData) {
		// TODO Auto-generated method stub
		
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
