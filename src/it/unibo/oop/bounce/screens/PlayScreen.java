package it.unibo.oop.bounce.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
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
	
	private OrthographicCamera gameCam;
	private Viewport gamePort;
	private Hud hud;
	
	private TiledMap map;
	private OrthogonalTiledMapRenderer mapRenderer;
	public static final float GAMEPPM = (float) 1.75;
	
	public PlayScreen(Bounce game) {
		this.game = game;
	}
	
	public void update(float delta) {
		handleInput(delta);
		gameCam.update();
		mapRenderer.setView(gameCam);
	}
	public void handleInput(float delta) {
		if(Gdx.input.isTouched()){
			gameCam.position.x +=100*delta;
		}
	}

	@Override
	public void dispose() {
		mapRenderer.dispose();
        map.dispose();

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
		//doesn't work.. :)
	public void render(float delta){
		update(delta);
		
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		mapRenderer.render();
		
		game.batch.setProjectionMatrix(hud.stage.getCamera().combined);
		
		//TODO: Non credo serva, ma teniamolo buono qui, forse serve dopo
		//game.batch.setProjectionMatrix(gameCam.combined);
		//game.batch.begin();
		//game.batch.end();
		hud.stage.draw();
		
			}

	public final void resize(final int width, final int height) {
        gamePort.update(width, height);
    }


	@Override
	public void resume() {
		// TODO Auto-generated method stub

	}

	@Override
	public void show() {
		gameCam = new OrthographicCamera();
        gamePort = new FitViewport(Bounce.V_WIDTH*GAMEPPM,Bounce.V_HEIGHT*GAMEPPM, gameCam);
        hud = new Hud(game.batch);
        
        map = new TmxMapLoader().load("levels/Level1.tmx");
        mapRenderer = new OrthogonalTiledMapRenderer(map);
        gameCam.position.set(gamePort.getWorldWidth()/2, gamePort.getWorldHeight()/2, 0);
	}

}
