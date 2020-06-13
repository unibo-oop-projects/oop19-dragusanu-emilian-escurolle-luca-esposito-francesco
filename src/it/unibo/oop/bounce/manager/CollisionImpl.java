package it.unibo.oop.bounce.manager;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;

public class CollisionImpl implements ContactListener {

	@Override
	public void beginContact(Contact collision) {
		final Fixture fixtureA = collision.getFixtureA();
        final Fixture fixtureB = collision.getFixtureB();
		
        final int collisionAB = fixtureA.getFilterData().categoryBits | fixtureB.getFilterData().categoryBits;
        
        switch(collisionAB) {
        case Manager.BOUNCE_ID|Manager.BLOCK_ID:
        case Manager.BOUNCE_ID|Manager.CHECKPOINT_ID:
        case Manager.BOUNCE_ID|Manager.THORN_ID:
        case Manager.BOUNCE_ID|Manager.LIFE_ID:
        case Manager.BOUNCE_ID|Manager.DEFLATER_ID:
        case Manager.BOUNCE_ID|Manager.PUMPER_ID:
        case Manager.BOUNCE_ID|Manager.RING_ID:
        case Manager.BOUNCE_ID|Manager.END_BLOCK_ID:
        case Manager.BOUNCE_ID|Manager.FINISH_BLOCK_ID:
        }
	}

	@Override
	public void endContact(Contact arg0) {
	}

	@Override
	public void postSolve(Contact arg0, ContactImpulse arg1) {
	}

	@Override
	public void preSolve(Contact arg0, Manifold arg1) {
	}

}
