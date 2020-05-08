package it.unibo.oop.bounce.game;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import it.unibo.oop.bounce.screens.PlayScreen;

public class Bounce extends Game{
	//utilizziamo Spritebatch che a sua volta utilizza batch che serve per 
	//disegnare rettangoli che fanno riferimento ad una texture
	//usefull right now,just for examples
	public SpriteBatch sprites;
	
	@Override
	public void create() {
		sprites = new SpriteBatch();
		setScreen(new PlayScreen(this));
		
	}
	
	public void render() {
		super.render();
	}

}
