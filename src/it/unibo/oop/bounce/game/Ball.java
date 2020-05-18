package it.unibo.oop.bounce.game;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

public class Ball extends Sprite{
	
	public static final int X_POS = 128*3;
	public static final int Y_POS = 128*6;
	public World world;
	public Body b2body;
	
	public Ball(World world) {
		this.world=world;
		defineBall();
	}

	public void defineBall() {
		final BodyDef def = new BodyDef();
        def.position.set(X_POS,Y_POS);
        def.type = BodyDef.BodyType.DynamicBody;
        b2body=world.createBody(def);
        FixtureDef fdef= new FixtureDef();
        CircleShape shape= new CircleShape();
        shape.setRadius(32);
        fdef.shape=shape;
        b2body.createFixture(fdef);
        
	}

}
