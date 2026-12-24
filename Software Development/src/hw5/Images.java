package hw5;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;
//import static java.util.stream.Collectors.*;

public class Images{

	public static Image transform(Image image, Function<Color,Color> adjuster){

/*
		var matrix=new ArrayList<ArrayList<Color>>();

		for(int y=0; y<image.getHeight(); y++){
			matrix.add(new ArrayList<Color>());
			for(int x=0; x<image.getWidth(); x++){
				matrix.get(y).add(image.getColor(x,y));
			}
		}
*/

		List<List<Color>> adjusted=image.getPixels().stream().map(row->row.stream().map(color->adjuster.apply(color)).collect(Collectors.toList()) ).collect(Collectors.toList());

		Image result = new Image(image.getHeight(),image.getWidth());

		for(int y=0; y<result.getHeight(); y++){
			for(int x=0; x<result.getWidth();x++){
					result.setColor(x,y,adjusted.get(y).get(x));
			}
		}
		return result;
	}
}