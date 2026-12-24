package hw5;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.junit.jupiter.api.BeforeAll;
import java.util.stream.Stream;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.DoubleSummaryStatistics;
import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;
//import static java.util.stream.Collectors.*;

	public class ImagesTest{

		private static Image test_image = new Image(2, 2);

		@BeforeAll
		public static void fixture(){

			test_image.setColor(0, 0, new Color(20,40,60));
			test_image.setColor(1, 0, new Color(200,210,220));

		}

		@Test
		public void binarizationtest(){

			Image binarization = Images.transform(test_image,
				color->{int average=(color.getGreenScale()+color.getRedScale()+color.getBlueScale())/3;
				if(average<=127){return new Color(0,0,0);}else{return new Color(255,255,255);}});

			assertEquals(0, binarization.getColor(0, 0).getBlueScale());
			assertEquals(255, binarization.getColor(1, 0).getBlueScale());

			}


		@Test
		public void graytest() {

			Image gray_transform = Images.transform(test_image,
				color->{int average=(color.getGreenScale()+color.getRedScale()+color.getBlueScale())/3; return new Color(average,average,average);});

			assertEquals(40, gray_transform.getColor(0, 0).getBlueScale());
			assertEquals(210, gray_transform.getColor(1, 0).getBlueScale());

		}

}