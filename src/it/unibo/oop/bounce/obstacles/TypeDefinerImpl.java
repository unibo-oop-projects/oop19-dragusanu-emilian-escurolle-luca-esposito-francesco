package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.maps.objects.CircleMapObject;
import com.badlogic.gdx.math.Ellipse;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.maps.objects.EllipseMapObject;
import com.badlogic.gdx.maps.objects.PolygonMapObject;


import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.screens.PlayScreen;

public class TypeDefinerImpl extends Entity implements TypeDefiner {
	
	private Fixture fixture;
	private final int RECTANGLE=1;
	private final int CIRCLE=2;
	private final int ELLIPSE=3;
	private final int CHECK = 4;

	public TypeDefinerImpl(PlayScreen playscreen, float x, float y, MapObject object) {
		super(playscreen, x, y, object);
		//getFixture().setUserData(this);
	}
	
	
	@Override
	public void setEntity(int shapeType) {
		final BodyDef bdf = new BodyDef();
		final CircleShape cShape= new CircleShape();
		
        final PolygonShape shape = new PolygonShape();
        final FixtureDef fixDef = new FixtureDef();
		bdf.type=BodyDef.BodyType.StaticBody;
		if(shapeType==RECTANGLE) {
			final Rectangle rect = ((RectangleMapObject) getObject()).getRectangle();
	        bdf.position.set(rect.getX()+rect.getWidth()/2,rect.getY()+rect.getHeight()/2);
	    	body=world.createBody(bdf);
	    	shape.setAsBox(rect.getWidth()/2, rect.getHeight()/2);
	    	
	    	fixDef.shape=shape;
	    	fixture=body.createFixture(fixDef);
	    	
		}else if(shapeType==CIRCLE) {
			final Circle circle = ((CircleMapObject) getObject()).getCircle();
//			bdf.position.set(circle.x+circle.radius/2, circle.y+circle.radius/2);
//			body=world.createBody(bdf);
//			shape.setAsBox(circle., hy);
			
	    	
	    	bdf.position.set(circle.x + circle.radius/2,circle.y+circle.radius/2);
	    	body=world.createBody(bdf);
	    	cShape.setRadius(circle.radius);
	    	fixDef.shape=cShape;
	    	
	    	
	    	body.createFixture(fixDef);
		}else if(shapeType==ELLIPSE) {
			final Ellipse ellipse = ((EllipseMapObject) getObject()).getEllipse();
			bdf.position.set(ellipse.x,ellipse.y);
			body=world.createBody(bdf);
			cShape.getRadius();
			fixDef.shape=cShape;
			body.createFixture(fixDef);
		}else if(shapeType==CHECK) {
			final Polygon polygon = ((PolygonMapObject) getObject()).getPolygon();
	        bdf.position.set(polygon.getX(),polygon.getY());
	    	body=world.createBody(bdf);
	    	shape.setAsBox(polygon.getScaleX(),polygon.getScaleY());
	    	
	    	fixDef.shape=shape;
//	    	fixture=body.createFixture(fixDef);
//			final Rectangle rect = ((RectangleMapObject) getObject()).getRectangle();
//	        bdf.position.set(rect.getX()+rect.getWidth()/2,rect.getY()+rect.getHeight()/2);
//	    	body=world.createBody(bdf);
//	    	shape.setAsBox(rect.getX(), rect.getY(), rect.getCenter(getPlacement()),polygon.getRotation() );
//	    	
//	    	fixDef.shape=shape;
	    	fixture=body.createFixture(fixDef);
			
		}
//			
//		}
		
	}
	public Fixture getFixture() {
		return fixture;
	}

}
