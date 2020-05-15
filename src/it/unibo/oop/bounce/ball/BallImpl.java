package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import it.unibo.oop.bounce.obstacles.Obstacles;
import it.unibo.oop.bounce.ball.Entity;

public class BallImpl extends Entity implements Ball {

	
	final boolean rolling;
	final boolean big;
	final boolean dead;
	final boolean jumping;
	

	
	private boolean isRolling;


	@Override // DRAGU
	public Body getBody() {
		// TODO Auto-generated method stub 
		return null;
	}

	@Override // DRAGU
	public boolean isBig() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override // DRAGU
	public boolean isDead() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override // DRAGU
	public void setBig(boolean value) {
		// TODO Auto-generated method stub
		
	}

	@Override // DRAGU
	public void big() {
		// TODO Auto-generated method stub
		
	}

	@Override // ESCU
	public void jump() {
		 body.applyLinearImpulse(new Vector2(0, 4f), body.getWorldCenter(), true);
		
	}

	@Override // ESCU
	public void movement(float direction) {
		if (direction > 0) {
            isRolling  = true;
            if (body.getLinearVelocity().x <= 2) {
                body.applyLinearImpulse(new Vector2(direction, 0), body.getWorldCenter(), true);
            }
        } else {
            isRolling  = true;
            if (body.getLinearVelocity().x >= -2) {
                body.applyLinearImpulse(new Vector2(direction, 0), body.getWorldCenter(), true);
            }
        }
		
	}

	@Override // ESCU
	public boolean isRolling() {
		return this.rolling;
	}

	@Override // DRAGU
	public void update(float dt) {
		// TODO Auto-generated method stub
		
	}

	@Override // DRAGU
	public void hit(Obstacles obstacle) {
		// TODO Auto-generated method stub
		
	}

	@Override // DRAGU
	public Vector2 getPosition() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override // DRAGU
	public void small() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setEntity() {
		// TODO Auto-generated method stub
		
	}
	

}
