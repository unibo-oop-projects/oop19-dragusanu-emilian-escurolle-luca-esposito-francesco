package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import it.unibo.oop.bounce.obstacles.Obstacles;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.manager.State;

public class BallImpl extends Entity implements Ball {

	private State currentState;
	private final State previousState;
	private State size;
	private final int SHAPE = 0;
	
	public static final int X_POS = 500;
	public static final int Y_POS = 400;
	public float RESPAWN_X=X_POS;
	public float RESPAWN_Y=Y_POS;
	private static float SMALL_RADIUS=11;
	private static float BIG_RADIUS=17;
	private int radius;
	private boolean rolling;
	private boolean jumping;
	private boolean getBig;
	private boolean getSmall;
	private boolean dead;
//	private MassData mass;	
	//private int lifes=3;
	//private final Hud hud; chiedi con francesco
	

	
	private boolean isRolling;

	public BallImpl(PlayScreen playscreen, float x, float y) {
		super(playscreen, x, y);
		rolling=false;
		getBig=false;
		getSmall=true;
		dead=false;
		jumping=false;
		currentState=State.STANDING;
		previousState=State.STANDING;;
		size=State.SMALL;
		
		//hud=sceen.getHud();
		//assetmanager
		
	}

	@Override // DRAGU
	public Body getBody() {
		return body;
	}
	
	@Override
	public final void setEntity(int SHAPETYPE) {
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(RESPAWN_X,RESPAWN_Y);
		setEnt.type = BodyDef.BodyType.DynamicBody;
		body=getWorld().createBody(setEnt);
		final FixtureDef fixDef= new FixtureDef();
		final CircleShape shape = new CircleShape();
		
		
		fixDef.shape = shape;

		body.createFixture(fixDef).setUserData(this);
		if(this.size==State.SMALL)
			smallBall();
		else
			bigBall();
	}
	
	private void bigBall() {
		// TODO Auto-generated method stub
		
		
		
		this.size=State.BIG;
		getWorld().destroyBody(body);
		
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(RESPAWN_X,RESPAWN_Y);
		
		setEnt.type = BodyDef.BodyType.DynamicBody;
		body = getWorld().createBody(setEnt);
		final FixtureDef fixDef = new FixtureDef();
		final CircleShape shape = new CircleShape();
		shape.setRadius(BIG_RADIUS);
		
		fixDef.shape = shape;
		
		//fixtures
		//body.createFixture(fixDef);
		body.createFixture(fixDef).setUserData(this);
	}

	private void smallBall() {
		
		
		this.size=State.SMALL;
		getWorld().destroyBody(body);
		
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(RESPAWN_X,RESPAWN_Y);
		
		setEnt.type = BodyDef.BodyType.DynamicBody;
		body = getWorld().createBody(setEnt);
		final FixtureDef fixDef = new FixtureDef();
		final CircleShape shape = new CircleShape();
		shape.setRadius(SMALL_RADIUS);
		
		fixDef.shape = shape;
		
		//fixtures
		//body.createFixture(fixDef);
		body.createFixture(fixDef).setUserData(this);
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
		getBig=true;
		getSmall=false;
		
	}

	@Override // ESCU
	public void jump() {
		//if (this.currentState != State.JUMPING && this.currentState != State.FALLING && this.currentState != State.DYING ) {
			body.applyLinearImpulse(new Vector2(0,10000), body.getLocalCenter(), true);
//			body.applyForceToCenter(0,10000, true);
//			body.applyForceToCenter(new Vector2(0,1000), true);

		//}
		
	}

	@Override // ESCU
	public void movement(float direction) {
		if (direction > 0) {
            rolling  = true;
            if (body.getLinearVelocity().x <= 200) {
                body.applyLinearImpulse(new Vector2(direction, 0), body.getWorldCenter(), true);
            }
        } else {
            rolling  = false;
            if (body.getLinearVelocity().x >= -200) {
                body.applyLinearImpulse(new Vector2(direction, 0), body.getWorldCenter(), true);
            }
        }
		
	}

	@Override // ESCU
	public boolean isRolling() {
		return this.rolling;
	}

	
	

	@Override // DRAGU
	public void hit(Obstacles obstacle) {
		//TO DO after enemies
		
	}

	@Override // DRAGU
	public Vector2 getPosition() {
		return this.body.getPosition();
	}

	@Override // DRAGU
	public void small() {
		
		
	}
	@Override // DRAG
	public State getState() {
		return this.currentState;
	}
	
	private void setState() {
//		if(dead||this.lifes<=0) {
//			dead=true;
//			this.state= State.DYING;
//			this.lifes--;
//			//scegliere se far andare verso il basso o esplosione
//		}else if (this.state==State.DYING||this.lifes>0 ) {
//			smallBall();
//			dead=false;
//			this.state= State.STANDING;
//		}/*else if (Big) {
//			
//		}*/
		if(body.getLinearVelocity().y >0)
			this.currentState=State.JUMPING;
		else if(body.getLinearVelocity().y <0)
			this.currentState=State.FALLING;
		else if(body.getLinearVelocity().x !=0)
			this.currentState= State.ROLLING;
		
		else this.currentState= State.STANDING;
	}
	

	@Override
	public void update(float dt) {
		setState();
	}

	@Override
	public void setRespawnX(float X) {
		RESPAWN_X=X;
	}

	@Override
	public void setRespawnY(float Y) {
		RESPAWN_Y=Y;
		
	}

	
	
	

}
