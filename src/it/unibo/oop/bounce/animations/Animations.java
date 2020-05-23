package it.unibo.oop.bounce.animations;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

import it.unibo.oop.bounce.screens.PlayScreen;

public abstract class Animations extends Sprite {
	
	protected TextureAtlas atlas = new TextureAtlas("sprites/Animation_Packer.txt");
	
	protected Body body;
	
	protected TextureRegion ballStand;
	
	protected Array<TextureRegion> frames;
	
	protected float radius = 42;
	protected float stateTimer;
	private static final int BOUNDS_WIDTH = 90;
	private static final int BOUNDS_HEIGHT = 90;
	
	public Animations(PlayScreen screen) {
		//super(screen.getAtlas().findRegion("animation_ball_small1"));
		ballStand = new TextureRegion(getTexture(),0,0,120,120);
		setBounds(0,0,BOUNDS_WIDTH,BOUNDS_HEIGHT);
		setRegion(ballStand);
		//TODO: guardare implementazione di MarioViewImpl per setAnimations(characterAnimation) 
	}
	
	public void cleanFrames() {
		frames.clear();
	}
	
	public void dispose() {
		atlas.dispose();
	}
	
	public void draw(final Batch batch) {
		super.draw(batch);
	}
	
	protected abstract void update(float dt);
	
	
}
