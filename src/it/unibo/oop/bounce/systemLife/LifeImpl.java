package it.unibo.oop.bounce.systemLife;

public class LifeImpl implements Life {
	
	private int lives = 3;

	@Override
	public void extraLife() {
		lives++;
		

	}

	@Override
	public void lessLife() {
		lives--;
		if(lives == 0) {
			
		}

	}
	
	

}
