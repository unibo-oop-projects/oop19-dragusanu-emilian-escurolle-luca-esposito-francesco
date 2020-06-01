package it.unibo.oop.bounce.screens;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import it.unibo.oop.bounce.game.Bounce;

public class Hud {
	
	public Stage stage;
	private Viewport viewport;
	
	private final Image lifes;
	private final Image ring;
	
	Label lifesLabel;
	Label ringLabel;
	
	public Hud(SpriteBatch sb) {
		lifes = new Image();
		lifes.setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("sprites/Lifes_Ball1.png"))));
		
		ring = new Image();
		ring.setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("sprites/Bar_Ring.png"))));
		
		viewport = new FitViewport(Bounce.V_WIDTH,Bounce.V_HEIGHT,new OrthographicCamera());
		stage = new Stage(viewport,sb);
		
		Table table = new Table();
		table.top();		
		table.setFillParent(true);
		
		lifesLabel = new Label(" LIFES : ",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		ringLabel = new Label(" RINGS : ",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		table.add(lifesLabel).expandX().padTop(10).padRight(1100);
		table.row();
		table.add(lifes).expandX().padTop(-30).padRight(1010);
		table.add(ringLabel).expandX().padTop(10);
		table.row();
		table.add(ringLabel).expandX().padTop(-40).padRight(300);
		table.row();
		table.add(ring).expandX().padTop(-40).padRight(215).prefSize(18, 32);
		stage.addActor(table);
	}

	public void dispose() {
		stage.dispose();
		
	}
	
}
