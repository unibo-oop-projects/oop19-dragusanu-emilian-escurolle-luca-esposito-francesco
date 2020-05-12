package it.unibo.oop.bounce.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import it.unibo.oop.bounce.game.Bounce;

public class Menu extends Game implements Screen {

	
	private final Viewport viewport;
	private final Stage stage;
	private final OrthographicCamera camera;
	private final Label playlabel;
	private final Label settinglabel;
	private final Label quitlabel;
	private int currentLabel;
	private final TextureRegion backgroundTexture;
	private final Bounce game;
	//private final Gamemanager manager;
	
	
	
	public Menu(final Bounce game) {
		this.game = game;
		viewport = new FitViewport(400,208,new OrthographicCamera());
		viewport.apply();
		stage = new Stage(viewport,game.batch);
		camera = new OrthographicCamera();
		camera.position.set(camera.viewportWidth / 2, camera.viewportHeight / 2, 0);
		camera.update();
		final Label.LabelStyle font = new Label.LabelStyle(new BitmapFont(), Color.WHITE);
		backgroundTexture = new TextureRegion(new Texture("background.jpg"));
		setCurrentLabel(1);
		playlabel = new Label("Play",font);
		settinglabel = new Label("Settings",font);
		quitlabel = new Label("Quit Game",font);
		final Table table = new Table();
		table.center();
		table.setFillParent(true);
		//da modificare, non lo voglio orizzontale ma verticale
		//aggiungere un back e la funzione select con "enter"l
		table.add(playlabel).expandX().padTop(55);
		table.row();
		table.add(settinglabel).expandX().padTop(10);
		table.row();
		table.add(quitlabel).expandX().padTop(10);
		stage.addActor(table);
	}
	@Override
	public void create() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void hide() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(final float delta) {
		game.batch.begin();
		game.batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth() / 3f, Gdx.graphics.getHeight() / 3f);
		game.batch.end();
		stage.act();
		stage.draw();
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		
	}
	public int getCurrentLabel() {
		return currentLabel;
	}
	public void setCurrentLabel(int currentLabel) {
		this.currentLabel = currentLabel;
	}

}
