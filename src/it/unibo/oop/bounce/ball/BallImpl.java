package it.unibo.oop.bounce.ball;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.Filter;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.MassData;

import it.unibo.oop.bounce.obstacles.Obstacles;
import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.manager.State;

public class BallImpl extends Entity implements Ball {

	private State currentState;
	private final State previousState;
	private State size;
	private final int SHAPE = 0;
	
	public static final int X_POS = 3900;
	public static final int Y_POS = 64;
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
	private final Hud hud;
	private Bounce game;
	private PlayScreen playscreen;

//	private MassData mass;	
	//private int lifes=3;
	//private final Hud hud; chiedi con francesco
	

	
	private boolean isRolling;

	public BallImpl(final PlayScreen playscreen, final float x, final float y, final Bounce game) {
		super(playscreen, x, y);
		rolling = false;
		getBig = false;
		getSmall = true;
		dead = false;
		jumping = false;
		currentState = State.STANDING;
		previousState = State.STANDING;
		size = State.SMALL;
		hud = playscreen.getHud();
		this.game=game;
		this.playscreen=playscreen;
		
		// assetmanager

	}

	@Override // DRAGU
	public Body getBody() {
		return this.body;
	}

	@Override
	public final void setEntity(final int shapet, final int shapetype) {
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(X_POS, Y_POS);
		setEnt.type = BodyDef.BodyType.DynamicBody;
		body = getWorld().createBody(setEnt);
		final FixtureDef fixDef = new FixtureDef();
		final CircleShape shape = new CircleShape();
		shape.setRadius(SMALL_RADIUS);
		
		fixDef.shape = shape;
		fixDef.filter.categoryBits = Manager.BOUNCE_ID;
		fixDef.filter.maskBits = Manager.BLOCK_ID | Manager.CHECKPOINT_ID | Manager.DEFLATER_ID | Manager.END_BLOCK_ID
				| Manager.FINISH_BLOCK_ID | Manager.LIFE_ID | Manager.PUMPER_ID | Manager.RING_ID | Manager.THORN_ID;
		

		body.createFixture(fixDef).setUserData(this);
	}
	
	public void bigBall() {
		final Vector2 position = body.getPosition();
		final Vector2 movSpeed = body.getLinearVelocity();
		for (final Fixture fixture : body.getFixtureList()) {
            final Filter filter = fixture.getFilterData();
            filter.maskBits = Manager.BLOCK_ID ;
            fixture.setFilterData(filter);
        }
		destroyEntity();
		
		
		this.size=State.BIG;
		
		
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(position);
		setEnt.type = BodyDef.BodyType.DynamicBody;
		setEnt.linearVelocity.set(movSpeed);
		body = getWorld().createBody(setEnt);
		
		final FixtureDef fixDef = new FixtureDef();
		final CircleShape shape = new CircleShape();
		shape.setRadius(BIG_RADIUS);
		shape.setPosition(new Vector2(0, 0));
		fixDef.shape = shape;
		fixDef.filter.categoryBits = Manager.BOUNCE_ID;
		fixDef.filter.maskBits = Manager.BLOCK_ID | Manager.CHECKPOINT_ID | Manager.DEFLATER_ID | Manager.END_BLOCK_ID
				| Manager.FINISH_BLOCK_ID | Manager.LIFE_ID | Manager.PUMPER_ID | Manager.RING_ID | Manager.THORN_ID;
		
		body.createFixture(fixDef).setUserData(this);
	}

	public void smallBall() {
		
		final Vector2 position = this.body.getPosition();
		final Vector2 movSpeed = this.body.getLinearVelocity();
		
		this.size=State.SMALL;
		
		getWorld().destroyBody(this.body);
		
		final BodyDef setEnt = new BodyDef();
		setEnt.position.set(RESPAWN_X,RESPAWN_Y);
		
		setEnt.type = BodyDef.BodyType.DynamicBody;
		this.body = getWorld().createBody(setEnt);
		final FixtureDef fixDef = new FixtureDef();
		final CircleShape shape = new CircleShape();
		shape.setRadius(SMALL_RADIUS);
		
		fixDef.shape = shape;
		fixDef.filter.categoryBits = Manager.BOUNCE_ID;
		fixDef.filter.maskBits = Manager.BLOCK_ID | Manager.CHECKPOINT_ID | Manager.DEFLATER_ID | Manager.END_BLOCK_ID
				| Manager.FINISH_BLOCK_ID | Manager.LIFE_ID | Manager.PUMPER_ID | Manager.RING_ID | Manager.THORN_ID;
		
		
		//fixtures
		//body.createFixture(fixDef);
		this.body.createFixture(fixDef).setUserData(this);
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
	public void setBig(final boolean value) {
		bigBall();
	}

	@Override // DRAGU
	public void big() {
		getBig=true;
		getSmall=false;
		
	}

	@Override 
	public void jump() {
		if (this.currentState != State.JUMPING && this.currentState != State.FALLING && this.currentState != State.DYING ) {
			this.body.applyLinearImpulse(new Vector2(0,110), this.body.getLocalCenter(), true);
		}
	}

	@Override 
	public void movement(final float speed) {
		this.rolling = true;
		if (speed > 0) {
                this.body.applyLinearImpulse(new Vector2(speed, 0), this.body.getWorldCenter(), true);
        } else {
                this.body.applyLinearImpulse(new Vector2(speed, 0), this.body.getWorldCenter(), true);
        }
	}

	@Override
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
		else if(body.getLinearVelocity().y <0) {
			this.currentState=State.FALLING;
			this.body.applyLinearImpulse(new Vector2(0,-10000), this.body.getLocalCenter(), true);
		}
		else if(body.getLinearVelocity().x !=0)
			this.currentState= State.ROLLING;
		
		else this.currentState= State.STANDING;
	}
	

	@Override
	public void update(final float dt) {
		if (body.getPosition().x <= -0.01f) {
            body.setTransform(body.getPosition().x + 0.01f, body.getPosition().y, 0);
            body.setLinearVelocity(new Vector2(0, 0));
		}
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
