package it.unibo.oop.bounce.maps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Manifold;

public class WorldListener implements ContactListener {

	//La classe ci permettere di tenere i log del mondo e di capire
	// con cosa stiamo facendo collide
	@Override
	//Quando due texture iniziano il collide
	public void beginContact(Contact arg0) {
		Gdx.app.log("Begin Contact", "Block");
		
	}

	@Override
	//quando due texture finiscono il collide
	public void endContact(Contact arg0) {
		Gdx.app.log("End Contact", "Block");
		
	}

	@Override
	//ci dice cosa succede quando facciamo un collide, angolo ecc
	public void postSolve(Contact arg0, ContactImpulse arg1) {
		// TODO Auto-generated method stub
		
	}

	@Override
	//Fa in modo che possiamo cambiare la caratteristiche del collide
	public void preSolve(Contact arg0, Manifold arg1) {
		// TODO Auto-generated method stub
		
	}

}
