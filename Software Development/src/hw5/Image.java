package hw5;

import java.util.ArrayList;
import java.util.List;

public class Image{

	private final int width;
	private final int height;
	private final ArrayList<ArrayList<Color>> pixels;

	public Image(int height, int width){

		if (height <= 0 || width <= 0){
			throw new IllegalArgumentException("dimensions are negative");
		}
		this.height = height;
		this.width = width;
		this.pixels = new ArrayList<>();

		for (int y = 0; y < height; y++) {
			ArrayList<Color> row = new ArrayList<>();
			for (int x = 0; x < width; x++) {
				row.add(new Color(0, 0, 0));
			}
			pixels.add(row);
		}
	}

	public int getHeight(){
		return height;
	}

	public int getWidth(){
		return width;
	}

	public Color getColor(int x, int y) {
		if (x < 0 || x >= width || y < 0 || y >= height) {
			throw new IndexOutOfBoundsException("pixel is not in the image");
		}
		return pixels.get(y).get(x);
	}

	public void setColor(int x, int y, Color color) {
		if (x < 0 || x >= width || y < 0 || y >= height) {
			throw new IndexOutOfBoundsException("pixel is not in the image");
		}
		if (color == null) {
			throw new IllegalArgumentException("color is null");
		}
		pixels.get(y).set(x, color);
	}

	public ArrayList<ArrayList<Color>> getPixels(){
		return pixels;
	}

}