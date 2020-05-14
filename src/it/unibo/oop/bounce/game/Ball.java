package it.unibo.oop.bounce.game;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

public class Ball extends Sprite{
	
	public World world;
	public Body b2body;
	
	public Ball(World world) {
		this.world=world;
		defineBall();
	}

	public void defineBall() {
		final BodyDef def = new BodyDef();
        def.position.set(128*3,128*6);
        def.type = BodyDef.BodyType.DynamicBody;
        b2body=world.createBody(def);
        FixtureDef fdef= new FixtureDef();
        CircleShape shape= new CircleShape();
        shape.setRadius(50);
        fdef.shape=shape;
        b2body.createFixture(fdef);
        
	}

}
