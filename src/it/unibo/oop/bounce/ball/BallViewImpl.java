package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.World;

import it.unibo.oop.bounce.animations.Animations;
import it.unibo.oop.bounce.manager.State;

public class BallViewImpl extends Animations implements BallView {
	
	public World world;
	public Body body;

	public State currentState;
	public State previousState;
	private TextureRegion ballStand;
	private Animation rollingBall;
	private float stateTimer;
	private Ball ball;
	private boolean rollingRight;
	
	public BallViewImpl() {
		ballStand = new TextureRegion(atlas.findRegion("animation_ball_small1"),0,0,120,120);
		rollingBall = setAnimation(1,3,"animation_ball_small1",120,120);
	}
	
	 private TextureRegion setSprite(final float delta) {
	        TextureRegion region = new TextureRegion();
	        region = getFrame(delta);
	        if (!rollingRight && !region.isFlipX()) {
	            region.flip(true, false);
	            rollingRight = false;
	        } else if (rollingRight && region.isFlipX()) {
	            region.flip(true, false);
	            rollingRight = true;
	        }
	        return region;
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
		rollingRight = ball.isRolling();
		setPosition(body.getPosition().x - getWidth()/2, body.getPosition().y - getHeight()/2);
		setRegion(getFrame(dt));

	}
	
	public TextureRegion getFrame(float dt) {
		 previousState = currentState;
		 currentState = ball.getState();  //ballimplement
		 stateTimer = currentState == previousState ? stateTimer +dt : 0;
		 
		 TextureRegion region = new TextureRegion();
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
		 
		 return region;
}

	@Override
	public void draw(final Batch batch) {
		super.draw(batch);
	
	}

}
