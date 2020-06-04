package it.unibo.oop.bounce.systemLife;

import it.unibo.oop.bounce.screens.GameOver;

public class LifeImpl implements Life {
	
	private int lives = 3;
	private GameOver gameOver;

	@Override
	public void extraLife() {
		lives++;
		

	}

	@Override
	public void lessLife() {
		lives--;
		if(lives == 0) {
			gameOver.dispose();
			//game.setScreen(new GameOver());
			
		}

	}
	
	public int getLives() {
		return this.lives;
	}
	
	

}
