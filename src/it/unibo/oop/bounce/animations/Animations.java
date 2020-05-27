package it.unibo.oop.bounce.animations;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

public abstract class Animations extends Sprite {
	
	protected TextureAtlas atlas = new TextureAtlas("sprites/Animation_Packer.txt");
	
	protected Body body;
	
	protected TextureRegion ballStand;
	
	protected Array<TextureRegion> frames;
	
	protected float radius = 42;
	protected float stateTimer;
	private static final int BOUNDS_WIDTH = 90;
	private static final int BOUNDS_HEIGHT = 90;
	
	public Animations() {
	}


	public Animations(final String nameRegion) {
		setRegion(new TextureRegion(atlas.findRegion(nameRegion),0,0,120,120));
		setBounds(getX(),getY(),BOUNDS_WIDTH,BOUNDS_HEIGHT);
		//TODO: guardare implementazione di MarioViewImpl per setAnimations(characterAnimation) 
	}
	
	
	//utilizza la libreria gdx non è un costruttore della classe
	public Animation setAnimation(final int nFrames,final String animationName,final float time) {
		frames = new Array<>();
		for (int i = 0; i< nFrames ; i++) {
			frames.add(new TextureRegion(atlas.findRegion(animationName),i*120,0,120,120));
		}
		return new Animation(time,frames);
		
	}
	public Animation setAnimation(final int startFrame, final int endFrame, final String animationName,
            final int height, final int width) {
        final float duration = 0.1f;
        frames = new Array<>();
        for (int i = startFrame; i < endFrame; i++) {
            frames.add(new TextureRegion(atlas.findRegion(animationName), i * 120, 0, height, width));
        }
        return new Animation(duration, frames);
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
