package enums;

public enum Sprite {

	BOUNCE("Bounceclone.png");
	
	private String path;
	
	private static final String DIR = "sprites";
	
	
	Sprite(final String spriteName){
		path = "/" + DIR + "/" + spriteName;
	}


	public String getPath() {
		return path;
	}

}
