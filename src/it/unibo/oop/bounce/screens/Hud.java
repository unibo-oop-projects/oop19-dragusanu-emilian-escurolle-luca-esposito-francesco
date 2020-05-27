package it.unibo.oop.bounce.screens;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import it.unibo.oop.bounce.game.Bounce;

public class Hud {
	
	public Stage stage;
	private Viewport viewport;
	
	private Integer worldTimer;
	private Integer score;
	private float timeCount;
	
	Label countdownLabel;
	Label scoreLabel;
	Label timeLabel;
	Label levelLabel;
	Label worldLabel;
	Label ballLabel;
	
	public Hud(SpriteBatch sb) {
		score = 0;
		
		viewport = new FitViewport(Bounce.V_WIDTH,Bounce.V_HEIGHT,new OrthographicCamera());
		stage = new Stage(viewport,sb);
		
		Table table = new Table();
		table.top();		
		table.setFillParent(true);
		
		scoreLabel = new Label(String.format("%06d",score),new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		levelLabel = new Label("Level-",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		worldLabel = new Label("world",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		ballLabel =new Label("bounce",new Label.LabelStyle(new BitmapFont(),Color.WHITE));
		
		table.add(ballLabel).expandX().padTop(15);
		table.add(worldLabel).expandX().padTop(15);
		table.row();
		table.add(scoreLabel).expandX();
		table.add(levelLabel).expandX();
		table.add(countdownLabel).expandX();
		
		stage.addActor(table);
	}

	public void dispose() {
		stage.dispose();
		
	}
	
}
