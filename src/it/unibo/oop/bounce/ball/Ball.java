package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;

import it.unibo.oop.bounce.manager.State;
import it.unibo.oop.bounce.obstacles.Obstacles;
// import Enum State

public interface Ball {
	
	Body getBody();
	
	// TODO: ENUM State
	State getState();
	
	boolean isBig();
	
	boolean isDead();
	
	void setBig(boolean value);
	
	void bigBall();
	
	void smallBall();
	
	void big();
	
	void jump();
	
	void movement(float direction);
	
	boolean isRolling();// DX positive 
	
	void update(float dt);
	
	void hit(Obstacles obstacle);
	
	Vector2 getPosition();
	
	void setRespawnX(float X);
	
	void setRespawnY(float Y);

	

	
	

}
