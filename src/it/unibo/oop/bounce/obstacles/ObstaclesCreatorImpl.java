package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.objects.CircleMapObject;
import com.badlogic.gdx.maps.objects.EllipseMapObject;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Ellipse;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.screens.PlayScreen;

public class ObstaclesCreatorImpl implements ObstaclesCreator {

	private final TiledMap map;
	private final PlayScreen playscreen; 
	private static final int BLOCK = 5;
	private static final int HALF_BLOCK = 3;
	private static final int CHECKPOINT = 6;
	private static final int THORN = 7;
	private static final int RING = 8;
	private static final int LIFE  = 9;
	private static final int DEFLATER = 4;
	private static final int PUMPER = 2;
	//private static final int FINISH_BLOCK;
	//private static final int END_BLOCK;
	
	public ObstaclesCreatorImpl(final PlayScreen playscreen) {
		this.playscreen = playscreen;
		this.map= playscreen.getMap();//Francesco
	}
	
	
	@Override
	public void createObstacles() {
		BodyDef bdef= new BodyDef();
	    //PolygonShape shape= new PolygonShape();
	    CircleShape circleShape = new CircleShape();
	    FixtureDef fdef= new FixtureDef();
	    Body body;
		for (int i = 0; i < 10; i++) {
			
            for (final MapObject rObject : map.getLayers().get(i).getObjects().getByType(RectangleMapObject.class)) {
            	final Rectangle rectangle = ((RectangleMapObject) rObject).getRectangle();
            	switch(i) {
            	case BLOCK:
            		new Block(playscreen, rectangle.getX(),rectangle.getY(),rObject);
            		break;
//            	case CHECKPOINT: 
//            		new Checkpoint(playscreen, rectangle.getX(),rectangle.getY(),rObject);
//            		break;
            	case THORN:
            		new Thorn(playscreen, rectangle.getX(),rectangle.getY(),rObject);
            		break;
            	case DEFLATER:
            		new Deflater(playscreen, rectangle.getX(),rectangle.getY(),rObject);
            		break;
            	case PUMPER:
            		new Pumper(playscreen, rectangle.getX(),rectangle.getY(),rObject);
            		break;
            	case RING:
            		new Ring(playscreen,rectangle.getX(),rectangle.getY(),rObject);
            		break;
            	}
//            	case FINISH_BLOCK:
//            		new FinishBlock(playscreen, rectangle.getX(),rectangle.getY(),rObject);
//            		break;
//            	case END_BLOCK:
//            		new EndBlock(playscreen, rectangle.getX(),rectangle.getY(),rObject);
            	}
            for(final MapObject obj: map.getLayers().get(i).getObjects().getByType(PolygonMapObject.class)){
				final Polygon polygon = ((PolygonMapObject) obj).getPolygon();
				switch(i) {
				case CHECKPOINT:
					new Checkpoint(playscreen, polygon.getX(),polygon.getY(),obj);
					break;
				}
            }
//            for (final MapObject cObject : map.getLayers().get(i).getObjects().getByType(CircleMapObject.class)) {
//            	final Circle circle = ((CircleMapObject) cObject).getCircle();
//            	switch (i) {
//            	case LIFE:
//            		new Life(playscreen,circle.x,circle.y,cObject);
//            		break;
//            	}
//            }
            for (final MapObject eObject : map.getLayers().get(i).getObjects().getByType(EllipseMapObject.class)) {
            	final Ellipse ellipse = ((EllipseMapObject)eObject).getEllipse();
            	switch (i) {
//            	case RING:
//            		new Ring(playscreen,ellipse.x,ellipse.y,eObject);
//            	
//            		break;
            	case LIFE:
            		new Life(playscreen,ellipse.x,ellipse.y,eObject);
            		break;
//            	}
            	}
            }
		}
	}}

