package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Array;

import it.unibo.oop.bounce.animations.Animations;
import it.unibo.oop.bounce.manager.State;
import it.unibo.oop.bounce.screens.PlayScreen;

public class BallViewImpl extends Animations implements BallView {
	
	public World world;
	public Body body;
	public PlayScreen screen;

	public State currentState;
	public State previousState;
	private TextureRegion ballStand;
	private Animation rollingBall;
	private float stateTimer;
	private Ball ball;
	
	public BallViewImpl(final PlayScreen playscreen) {
		super(playscreen);
		Array<TextureRegion> frames = new Array<TextureRegion>();
		for(int i = 1; i<4 ; i++) {
			frames.add(new TextureRegion(getTexture(), 1*120,0,120,120));
		}
		rollingBall = new Animation(0.1f, frames);
		frames.clear();
		//mettiamo 1*108 perchè è la grandezza della prima pallina che è grande, quindi
		//passiamo oltre e prendiamo i pixel successivi
		ballStand = new TextureRegion(getTexture(),0,0,120,120);
		
		setBounds(0,0,90,90);
		setRegion(ballStand);
	}

	@Override
	public void setBall(Ball ball) {
		this.ball = ball;
		this.body = ball.getBody();

	}

	@Override
	public float getStateTimer() {
		return stateTimer;
	}

	@Override
	public void update(float dt) {
		setPosition(body.getPosition().x - getWidth()/2, body.getPosition().y - getHeight()/2);
		setRegion(getFrame(dt));

	}
	
	public TextureRegion getFrame(float dt) {
		 //currentState = ball.getState();   getState in ballImpl??
		 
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
		 
		 
		 stateTimer = currentState == previousState ? stateTimer +dt : 0;
		 previousState = currentState;
		 return region;
}

	@Override
	public void draw(final Batch batch) {
		super.draw(batch);
	
	}

}
