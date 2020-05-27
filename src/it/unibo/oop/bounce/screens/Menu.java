package it.unibo.oop.bounce.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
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
import it.unibo.oop.bounce.manager.Manager;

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
	private final Manager manager;
	
	
	
	public Menu(final Bounce game) {
		manager = Manager.managerInstance;
		this.game = game;
		viewport = new FitViewport(1200,624,new OrthographicCamera());
		viewport.apply();
		stage = new Stage(viewport,game.batch);
		camera = new OrthographicCamera();
		camera.position.set(camera.viewportWidth / 2, camera.viewportHeight / 2, 0);
		camera.update();
		final Label.LabelStyle font = new Label.LabelStyle(new BitmapFont(), Color.WHITE);
		backgroundTexture = new TextureRegion(new Texture("sprites/fontbounce2.jpg"));
		currentLabel = 1;	
		playlabel = new Label("PLAY",font);
		playlabel.setFontScale(2);
		settinglabel = new Label("Settings",font);
		settinglabel.setFontScale(2);
		quitlabel = new Label("Quit Game",font);
		quitlabel.setFontScale(2);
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
		update(delta);
		game.batch.begin();
		game.batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
		game.batch.end();
		stage.act();
		stage.draw();
	}

	private void update(float delta) {
		handleInput();
		switch (currentLabel) {
		
		case 1:
            playlabel.setColor(Color.RED);
            settinglabel.setColor(Color.WHITE);
            quitlabel.setColor(Color.WHITE);
            break;

        case 2:
            playlabel.setColor(Color.WHITE);
            settinglabel.setColor(Color.RED);
            quitlabel.setColor(Color.WHITE);
            break;

        case 3: 
            playlabel.setColor(Color.WHITE);
            settinglabel.setColor(Color.WHITE);
            quitlabel.setColor(Color.RED);
            break;
        default:
            break;

		}
		
	}
	private void handleInput() {
		 if (Gdx.input.isKeyJustPressed(Keys.DOWN)) {
	            if (currentLabel == 1) {
	                currentLabel = 2;
	            } else if (currentLabel == 2) {
	                currentLabel = 3;
	            } else if (currentLabel == 3) {
	                currentLabel = 1;
	            }
	        }
	        if (Gdx.input.isKeyJustPressed(Keys.UP)) {
	            if (currentLabel == 1) {
	                currentLabel = 3;
	            } else if (currentLabel == 2) {
	                currentLabel = 1;
	            } else if (currentLabel == 3) {
	                currentLabel = 2;
	            }
	        }
	        if (Gdx.input.isKeyJustPressed(Keys.ENTER)) {
	            select();
	        }
		
	}
	private void select() {
		switch (currentLabel) {
        case 1:
            game.setScreen(new PlayScreen(game));
        default:
            break;
		}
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
	public final void dispose() {
		stage.dispose();
		game.batch.dispose();
	}

}
