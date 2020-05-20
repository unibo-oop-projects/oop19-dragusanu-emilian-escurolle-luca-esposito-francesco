package it.unibo.oop.bounce.game;


import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;

import it.unibo.oop.bounce.screens.PlayScreen;

public class Ball extends Sprite{
	
	public static final int X_POS = 128*3;
	public static final int Y_POS = 130;
	public enum State {STANDING,FALLING,ROLLING,JUMPING };
	public State currentState;
	public State previousState;
	
	public World world;
	public Body b2body;
	private TextureRegion ballStand;
	private Animation rollingBall;
	private Animation jumpingBall;
	private float stateTimer;
	private boolean rollingRight;
	
	public Ball(World world,PlayScreen screen) {
		super(screen.getAtlas().findRegion("animation_ball_small1"));
		this.world=world;
		
		currentState = State.STANDING;
		previousState = State.STANDING;
		stateTimer = 0;
		rollingRight = true;
		
		Array<TextureRegion> frames = new Array<TextureRegion>();
		for(int i = 1; i<4 ; i++) {
			frames.add(new TextureRegion(getTexture(), 1*120,0,120,120));
		}
		rollingBall = new Animation(0.1f, frames);
		frames.clear();
		//mettiamo 1*108 perchè è la grandezza della prima pallina che è grande, quindi
		//passiamo oltre e prendiamo i pixel successivi
		ballStand = new TextureRegion(getTexture(),0,0,120,120);
		
		defineBall();
		setBounds(0,0,90,90);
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
		setRegion(getFrame(delta));
	}
	public TextureRegion getFrame(float delta) {
		 currentState = getState();
		 
		 TextureRegion region;
		 switch(currentState) {
		 case ROLLING:
			 region = rollingBall.getKeyFrame(stateTimer,true);
			 break;
		 case FALLING:
		 case STANDING:
			 default:
				 region = ballStand;
				 break;
		 }
		 
		 if((b2body.getLinearVelocity().x < 0 || !rollingRight) && !region.isFlipX()) {
			 region.flip(true,false);
			 rollingRight = false;
		 }
		 else if((b2body.getLinearVelocity().x > 0 || rollingRight) && region.isFlipX()) {
			 region.flip(true, false);
			 rollingRight = true;
		 }
		 
		 stateTimer = currentState == previousState ? stateTimer +delta : 0;
		 previousState = currentState;
		 return region;
}

	private State getState() {
		if(b2body.getLinearVelocity().y >0)
			return State.JUMPING;
		else if(b2body.getLinearVelocity().y <0)
			return State.FALLING;
		else if(b2body.getLinearVelocity().x !=0)
			return State.ROLLING;
		else return State.STANDING;
	}
}