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
import it.unibo.oop.bounce.systemLife.LifeImpl;

public class Hud {
	
	public Stage stage;
	private Viewport viewport;
	
	private final Image lifeImage;
	private final Image ringImage;
	
	Label lifeImageLabel;
	Label ringImageLabel;
	Label lifeLabel;
	Label ringLabel;
	private LifeImpl life;
	private int lifeCounter;
	private int ringCounter = 6;
	
	public Hud(SpriteBatch sb) {
		lifeCounter = 3;
		//ringCounter = 6;
		lifeImage = new Image();
		lifeImage.setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("sprites/Lifes_Ball1.png"))));
		
		ringImage = new Image();
		ringImage.setDrawable(new TextureRegionDrawable(new TextureRegion(new Texture("sprites/Bar_Ring.png"))));
		
		viewport = new FitViewport(Bounce.V_WIDTH,Bounce.V_HEIGHT,new OrthographicCamera());
		stage = new Stage(viewport,sb);
		
		Table table = new Table();
		table.top();		
		table.setFillParent(true);
		
		lifeImageLabel = new Label(" LIVES : ",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		ringImageLabel = new Label(" RINGS : ",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		lifeLabel = new Label(String.format("X %d", lifeCounter), new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		ringLabel = new Label(String.format("X %d", ringCounter), new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		table.add(lifeImageLabel).expandX().padTop(10).padRight(1100);
		table.row();
		table.add(lifeImage).expandX().padTop(-30).padRight(1010);
		table.add(ringImageLabel).expandX().padTop(10);
		table.row();
		table.add(ringImageLabel).expandX().padTop(-40).padRight(300);
		table.row();
		table.add(ringImage).expandX().padTop(-40).padRight(215).prefSize(18, 32);
		table.row();
		table.add(lifeLabel).expandX().padTop(-40).padRight(950);
		table.row();
		table.add(ringLabel).expandX().padTop(-40).padRight(160);
		stage.addActor(table);
	}

	public void dispose() {
		stage.dispose();
		
	}
	
	public void lessLives() {
		lifeCounter = getLifeCounter() - 1;	
	}

	public int getLifeCounter() {
		return lifeCounter;
	}
	
	public void lessRings() {
		ringCounter= getRingCounter() -1;
		ringLabel  = new Label(String.format("X %d", ringCounter), new Label.LabelStyle(new BitmapFont(),Color.WHITE));
	}
	
	public int getRingCounter() {
		return ringCounter;
	}
}