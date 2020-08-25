package it.unibo.oop.bounce.obstacles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.FixtureDef;

import it.unibo.oop.bounce.ball.Ball;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.screens.PlayScreen;
import it.unibo.oop.bounce.screens.WinScreen;
import it.unibo.oop.bounce.screens.Hud;

public class FinishBlock  implements Obstacles{
	private Fixture fixture;
	private final Hud hud;
	private Bounce game;


	public FinishBlock(final PlayScreen playscreen, float x, float y, MapObject rObject) {
		TypeDefinerImpl typeDef = new TypeDefinerImpl(playscreen, x, y, rObject);
		typeDef.setEntity(1, 9);
//		final FixtureDef fixDef = new FixtureDef();
//		fixDef.filter.categoryBits=Manager.FINISH_BLOCK_ID;
//		fixDef.filter.maskBits=Manager.BOUNCE_ID;
		typeDef.setCategoryFilter(Manager.FINISH_BLOCK_ID);
        fixture = typeDef.getFixture();
        fixture.setUserData(this);
        this.hud=playscreen.getHud();
        this.game=new Bounce();
	}

	@Override
	public void onCollide(final Ball ball) {
		Gdx.app.log("collision", "finish block");
		ball.bigBall();
		
		
		
	}
}
