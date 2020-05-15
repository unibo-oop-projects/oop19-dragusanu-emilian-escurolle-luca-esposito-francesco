package it.unibo.oop.bounce.manager;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.utils.Disposable;

import it.unibo.oop.bounce.game.Bounce;

public class Manager implements Disposable {
	
	private final AssetManager assetManager;
	public static Manager managerInstance;
	public Bounce bounce;
	
	public static final int CAM_DISTANCE = 200;
	
	public static final int NOTHING_BIT = 0;
	public static final int BLOCK_BIT = 1;
	public static final int BOUNCE_BIT = 2;
	public static final int RING_BIT = 4;
	public static final int CHECKPOINT_BIT = 8;
	public static final int THORN_BIT = 16;
	public static final int LIFE_BIT = 32;
	
	
	
	public Manager(final Bounce bounce) {
		this.bounce = bounce;
		if(managerInstance == null) {
			managerInstance = this;
		}
		assetManager = new AssetManager();
	}

	

	public final AssetManager getAssetManager() {
		return assetManager;
	}



	public void dispose() {
		assetManager.dispose();
	}
	
	//TODO: fare il level con get current lvl
	//TODO: load AUDIO;
}
