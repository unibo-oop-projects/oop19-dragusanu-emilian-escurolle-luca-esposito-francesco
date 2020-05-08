package it.unibo.oop.bounce.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import it.unibo.oop.bounce.game.Bounce;

public class PlayScreen implements Screen {
	//Utilizziamo la "Orthograpic Camera" per proiettare lo schermo
	//Potremmo utilizzare altre View port come "StretchViewport" oppure "ScreenViewPort"
	//ma ci interessa una Gui portatile su più dispositivi
	// la Fit port permette di settare uno schermo con bordi neri e permette di mantenere una 
	//qualità alta per diverse tipologie di monitor
	private Bounce game;
	Texture texture;
	private OrthographicCamera gameCam;
	private Viewport gamePort;

	public PlayScreen(Bounce game) {
		this.game = game;
		texture = new Texture("font.jpg");
		gameCam = new OrthographicCamera();
		gamePort = new FitViewport(800, 480,gameCam);
		
	}
	@Override
	public void dispose() {
		// TODO Auto-generated method stub

	}

	@Override
	public void hide() {
		// TODO Auto-generated method stub

	}

	@Override
	public void pause() {
		// TODO Auto-generated method stub

	}
		//il render permette di visualizzare l'applicazione
		// con clear color creiamo uno sfondo (red/green/blue/alpha) in questo caso rosso(di prova)
		//con begin,draw,end creiamo la finestra,ci mettiamo la texture,e poi la chiudiamo"
		//why doesn't work?
	@Override
	public void render(float arg0) {
		Gdx.gl.glClearColor(1, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		game.sprites.begin();
		game.sprites.draw(texture, 0, 0);
		game.sprites.end();

	}

	@Override
	public void resize(int arg0, int arg1) {
		// TODO Auto-generated methogad stub

	}

	@Override
	public void resume() {
		// TODO Auto-generated method stub

	}

	@Override
	public void show() {
		// TODO Auto-generated method stub

	}

}
