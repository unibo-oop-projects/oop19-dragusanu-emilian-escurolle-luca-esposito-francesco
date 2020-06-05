package it.unibo.oop.bounce.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.objects.CircleMapObject;
import com.badlogic.gdx.maps.objects.EllipseMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Ellipse;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import it.unibo.oop.bounce.ball.BallImpl;
import it.unibo.oop.bounce.ball.BallViewImpl;
import it.unibo.oop.bounce.ball.MovementImpl;
import it.unibo.oop.bounce.game.Bounce;
import it.unibo.oop.bounce.manager.Manager;
import it.unibo.oop.bounce.maps.WorldListener;
import it.unibo.oop.bounce.obstacles.ObstaclesCreatorImpl;

public class PlayScreen implements Screen {
	//Utilizziamo la "Orthograpic Camera" per proiettare lo schermo
	//Potremmo utilizzare altre View port come "StretchViewport" oppure "ScreenViewPort"
	//ma ci interessa una Gui portatile su più dispositivi
	// la Fit port permette di settare uno schermo con bordi neri e permette di mantenere una 
	//qualità alta per diverse tipologie di monitor
	
	private final Manager manager;
	private Bounce game;
	private TextureAtlas atlas;
	private OrthographicCamera gameCam;
	private Viewport gamePort;
	private Hud hud;
	
	private TiledMap map;
	private OrthogonalTiledMapRenderer mapRenderer;
	private World world;
	private Box2DDebugRenderer b2dr;
	
	private MovementImpl player;
	public static final float GAMEPPM = (float) 1.75;
	public static final float PPM = (float) 1.75;
	
	public PlayScreen(Bounce game) {
		this.game = game;
		this.manager = Manager.managerInstance;
		if(this.manager.getDisableAudio()) {
			Manager.music.play();
		}
	}
        

@Override
public void show() {
	gameCam = new OrthographicCamera();
    gamePort = new FitViewport(Bounce.V_WIDTH*GAMEPPM,Bounce.V_HEIGHT*GAMEPPM, gameCam);
    hud = new Hud(game.batch);
    
    map = new TmxMapLoader().load("levels/Level1.tmx");
    mapRenderer = new OrthogonalTiledMapRenderer(map,1);
    gameCam.position.set(gamePort.getWorldWidth()/2, gamePort.getWorldHeight()/2, 0);
    world= new World(new Vector2 (0,-50),true);
    b2dr= new Box2DDebugRenderer();
    player = new MovementImpl(new BallImpl(this,128,128), new BallViewImpl());
    
 
   
   // world.setContactListener(new WorldListener());
    //Body della pallina da mettere in una classe createBody o cose similil
    BodyDef bdef= new BodyDef();
    PolygonShape shape= new PolygonShape();
    CircleShape circleShape = new CircleShape();
    FixtureDef fdef= new FixtureDef();
    Body body;
    ObstaclesCreatorImpl oci = new ObstaclesCreatorImpl(this);
    oci.createObstacles();
    
//    for (MapObject object:map.getLayers().get(5).getObjects().getByType(RectangleMapObject.class)) {
//    	Rectangle rect= ((RectangleMapObject)object).getRectangle();
//    	bdef.type=BodyDef.BodyType.StaticBody;
//    	bdef.position.set(rect.getX()+rect.getWidth()/2,rect.getY()+rect.getHeight()/2);
//    	body=world.createBody(bdef);
//    	shape.setAsBox(rect.getWidth()/2, rect.getHeight()/2);
//    	fdef.shape=shape;
//    	body.createFixture(fdef);
////      for (MapObject object:map.getLayers().get(7).getObjects().getByType(CircleMapObject.class)) {
////    	Circle circ= ((CircleMapObject) object).getCircle();
////    	bdef.type=BodyDef.BodylType.StaticBody;
////    	bdef.positLion.set(circ.x + circ.radius/2,circ.y+circ.radius/2);
////    	body=world.createBody(bdef);
////    	circleShape.setRadius(400);
////    	fdef.shape=shape;
////    	body.createFixture(fdef);
////    }
//    }
    
//    for (MapObject object:map.getLayers().get(7).getObjects().getByType(RectangleMapObject.class)) {
//    	Rectangle rect= ((RectangleMapObject)object).getRectangle();
//    	bdef.type=BodyDef.BodyType.StaticBody;
//    	bdef.position.set(rect.getX()+rect.getWidth()/2,rect.getY()+rect.getHeight()/2);
//    	body=world.createBody(bdef);
//    	shape.setAsBox(rect.getWidth()/2, rect.getHeight()/2);
//    	fdef.shape=shape;
//    	body.createFixture(fdef);
//    }
    
}

	

	public void update(float delta) {
//		handleInput(delta);
		world.step(1/60f, 6, 2);
		player.update(delta);
		gameCam.position.x=player.getBody().getPosition().x;
		gameCam.update();
		mapRenderer.setView(gameCam);
		
	}
	
//	private void handleInput(float delta) {
//		
//			if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
//				player.b2body.applyLinearImpulse(new Vector2 (0,100f), player.b2body.getWorldCenter(), true);
//			}
//			if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
//				player.b2body.applyLinearImpulse(new Vector2 (1200f,0), player.b2body.getWorldCenter(), true);
//			}
//			if(Gdx.input.isKeyPressed(Input.Keys.LEFT) && player.b2body.getLinearVelocity().x>=-100) {
//				player.b2body.applyLinearImpulse(new Vector2 (-1200f,0), player.b2body.getWorldCenter(), true);
//			}
//		
//	}

	@Override
	public void dispose() {
		mapRenderer.dispose();
        map.dispose();
        hud.dispose();
        b2dr.dispose();
        
        
	}
		//il render permette di visualizzare l'applicazione
		// con clear color creiamo uno sfondo (red/green/blue/alpha) in questo caso rosso(di prova)
		//con begin,draw,end creiamo la finestra,ci mettiamo la texture,e poi la chiudiamo"
		//doesn't work.. :)
	@Override
	public void render(float delta){
		update(delta);
		
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		mapRenderer.render();
		b2dr.render(world, gameCam.combined);
		
		
		game.batch.setProjectionMatrix(hud.stage.getCamera().combined);
		
		//TODO: Non credo serva, ma teniamolo buono qui, forse serve dopo
		game.batch.setProjectionMatrix(gameCam.combined);
		game.batch.begin();
		player.draw(game.batch);
		game.batch.end();
		hud.stage.draw();
		}
	
	@Override
	public final void resize(final int width, final int height) {
        gamePort.update(width, height);
    }
	
	public TextureAtlas getAtlas() {
		return atlas;
	}
	
	public World getWorld() {
		return world;
	}
	
	public TiledMap getMap() {
		return map;
	}


	@Override
	public void resume() {

	}

	@Override
	public void hide() {
	}

	@Override
	public void pause() {
	}


	public  Hud getHud() {
		return hud;
	}


}
