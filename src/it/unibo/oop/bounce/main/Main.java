package it.unibo.oop.bounce.main;

import com.badlogic.gdx.backends.lwjgl.LwjglApplication;
import com.badlogic.gdx.backends.lwjgl.LwjglApplicationConfiguration;

import it.unibo.oop.bounce.game.Bounce;

public class Main {

	private Main() {
		
	}
	//creare classe per tutte le costanti
	public static void main(String[] args) {
		final LwjglApplicationConfiguration config = new LwjglApplicationConfiguration();
		config.width = 1200;
		config.height = 640;
		new LwjglApplication( new  Bounce(), config);
	}

}
