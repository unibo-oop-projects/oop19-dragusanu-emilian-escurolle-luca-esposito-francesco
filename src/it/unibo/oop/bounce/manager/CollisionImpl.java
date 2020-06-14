package it.unibo.oop.bounce.manager;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.obstacles.Obstacles;




public class CollisionImpl implements ContactListener {

	@Override
	public void beginContact(Contact collision) {
		final Fixture fixtureA = collision.getFixtureA();
        final Fixture fixtureB = collision.getFixtureB();
		
        final int collisionAB = fixtureA.getFilterData().categoryBits | fixtureB.getFilterData().categoryBits;
        
        switch(collisionAB) {
        case Manager.BOUNCE_ID|Manager.BLOCK_ID:
        case Manager.BOUNCE_ID|Manager.CHECKPOINT_ID:
        	if (fixtureA.getFilterData().categoryBits == Manager.BOUNCE_ID) {
                ((Obstacles) fixtureA.getUserData()).onCollide((Ball) fixtureB.getUserData());
            } else {
                ((Obstacles) fixtureB.getUserData()).onCollide((Ball) fixtureA.getUserData());
            }
        	break;
        case Manager.BOUNCE_ID|Manager.THORN_ID:
        	if (fixtureA.getFilterData().categoryBits == Manager.BOUNCE_ID) {
                ((Obstacles) fixtureA.getUserData()).onCollide((Ball) fixtureB.getUserData());
            } else {
                ((Obstacles) fixtureB.getUserData()).onCollide((Ball) fixtureA.getUserData());
            }
        	break;
        case Manager.BOUNCE_ID|Manager.LIFE_ID:
        	if (fixtureA.getFilterData().categoryBits == Manager.BOUNCE_ID) {
                ((Obstacles) fixtureA.getUserData()).onCollide((Ball) fixtureB.getUserData());
            } else {
                ((Obstacles) fixtureB.getUserData()).onCollide((Ball) fixtureA.getUserData());
            }
        	break;
        case Manager.BOUNCE_ID|Manager.DEFLATER_ID:
        	if (fixtureA.getFilterData().categoryBits == Manager.BOUNCE_ID) {
                ((Obstacles) fixtureA.getUserData()).onCollide((Ball) fixtureB.getUserData());
            } else {
                ((Obstacles) fixtureB.getUserData()).onCollide((Ball) fixtureA.getUserData());
            }
        	break;
        case Manager.BOUNCE_ID|Manager.PUMPER_ID:
        case Manager.BOUNCE_ID|Manager.RING_ID:
        case Manager.BOUNCE_ID|Manager.END_BLOCK_ID:
        case Manager.BOUNCE_ID|Manager.FINISH_BLOCK_ID:
        }
	}
	private void contat() {
		final Fixture fixtureA = collision.getFixtureA();
        final Fixture fixtureB = collision.getFixtureB();
		if (fixtureA.getFilterData().categoryBits == Manager.BOUNCE_ID) {
            ((Obstacles) fixtureA.getUserData()).onCollide((Ball) fixtureB.getUserData());
        } else {
            ((Obstacles) fixtureB.getUserData()).onCollide((Ball) fixtureA.getUserData());
        }
    	break;
	}

	@Override
	public void endContact(Contact collision) {
	}

	@Override
	public void postSolve(Contact collision, ContactImpulse contactImpulse) {
	}

	@Override
	public void preSolve(Contact collision, Manifold manifold) {
	}

}
