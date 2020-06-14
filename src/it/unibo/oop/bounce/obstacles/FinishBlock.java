package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.BodyDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.ball.Entity;
import it.unibo.oop.bounce.screens.PlayScreen;

public class FinishBlock  implements Obstacles{
	final FinishBlockView block;
	final Batch batch = null;

	public FinishBlock(PlayScreen playscreen, float x, float y, MapObject rObject) {
		this.block = new FinishBlockView();
		block.draw(batch);
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1);
	
	}

	@Override
	public void onCollide(Ball ball) {
		
	}
}
