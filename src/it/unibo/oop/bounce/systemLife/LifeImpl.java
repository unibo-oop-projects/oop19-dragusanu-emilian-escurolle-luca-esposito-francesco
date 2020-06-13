package it.unibo.oop.bounce.systemLife;

import it.unibo.oop.bounce.screens.GameOver;
import it.unibo.oop.bounce.screens.Hud;
import it.unibo.oop.bounce.screens.PlayScreen;

public class LifeImpl implements Life {
	
	public int lives;
	private GameOver gameOver;
	private final Hud hud;
	
	

	public LifeImpl(PlayScreen playscreen) {
		this.lives = 3;
		this.hud = playscreen.getHud();
	}

	@Override
	public void extraLife() {
		lives++;
		

	}

	@Override
	public void lessLife() {
		lives--;
		hud.lessLives();
		if(lives == 0) {
			gameOver.dispose();
			//game.setScreen(new GameOver());
			
		}

	}
	
	public int getLives() {
		return this.lives;
	}
	
	public void checkpoint() {
		
	}
	
	

}
