package it.unibo.oop.bounce.game;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;

import it.unibo.oop.bounce.screens.PlayScreen;

public class Ball extends Sprite{
	
	public static final int X_POS = 128*3;
	public static final int Y_POS = 128*6;
	public World world;
	public Body b2body;
	private TextureRegion ballStand;
	
	public Ball(World world,PlayScreen screen) {
		super(screen.getAtlas().findRegion("ball_small@2x"));
		this.world=world;
		defineBall();
		//mettiamo 1*108 perchè è la grandezza della prima pallina che è grande, quindi
		//passiamo oltre e prendiamo i pixel successivi
		ballStand = new TextureRegion(getTexture(),1*108,0,80,80);
		setBounds(0,0,80,80);
		setRegion(ballStand);
	}

	public void defineBall() {
		final BodyDef def = new BodyDef();
        def.position.set(X_POS,Y_POS);
        def.type = BodyDef.BodyType.DynamicBody;
        b2body=world.createBody(def);
        FixtureDef fdef= new FixtureDef();
        CircleShape shape= new CircleShape();
        shape.setRadius(42);
        fdef.shape=shape;
        b2body.createFixture(fdef);
        
	}
	
	public void update(float delta) {
		setPosition(b2body.getPosition().x - getWidth()/2, b2body.getPosition().y - getHeight()/2);
	}

}
