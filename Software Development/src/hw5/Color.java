package hw5;

public class Color{

	private final int redScale;
	private final int greenScale;
	private final int blueScale;

	public Color(int r, int g, int b){
		if(r<0||r>255||g<0||g>255||b<0||b>255){
			throw new IllegalArgumentException("color must be between 0 and 255");
		}
		this.redScale=r;
		this.greenScale=g;
		this.blueScale=b;
	}

	public int getRedScale(){
		return redScale;
	}

	public int getGreenScale(){
		return greenScale;
	}

	public int getBlueScale(){
		return blueScale;
	}
}