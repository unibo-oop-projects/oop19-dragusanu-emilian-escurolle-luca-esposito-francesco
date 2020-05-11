package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.physics.box2d.Body;

public class MovementImpl implements Movement {
	
	private final Ball ball;
	private final BallView ballView;
	private boolean blockBall;
	// TODO: private final static float VELOCITY=0.1f;
	
	



	public MovementImpl(final Ball ball, final BallView ballView) {
		this.ball = ball;
		this.ballView = ballView;
		this.blockBall = false;
		// TODO: guarda setPlayer in BallView;
	}

	@Override
	public Body getBody() {
		return this.ball.getBody();
		// TODO: CAPIRE!!!!!!
	}
	
	@Override
	public void update(float dt) {
		// TODO: handleInput();
		// ball.update();
		// ballView.update();
		
		
	}

	@Override
	public void draw(final Batch batch) {
		// TODO: ballView.draw(batch);
		
		
	}

	@Override
	public void setBlockBall() {
		this.blockBall = true;
	}
	
	private void handleInput() {
		if(!ball.isDead() && !blockBall) {
			if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
				ball.jump();
			}
			if(Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
				ball.movement(ROLLING);
			}
			if(Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
				ball.movement(-ROLLING);
			}
		}
	}
	
	final boolean isLocked() {
		return this.blockBall;
	}

}
