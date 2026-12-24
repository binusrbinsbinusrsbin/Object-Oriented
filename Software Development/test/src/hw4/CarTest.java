package hw4;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.junit.jupiter.api.BeforeAll;
import java.util.stream.Stream;
import java.util.List;
//import java.util.stream.Collectors;
import static java.util.stream.Collectors.*;
import java.util.Map;
import java.util.HashMap;
import java.util.DoubleSummaryStatistics;
import java.util.Arrays;


public class CarTest {

private static ArrayList<Car> cars;

	@BeforeAll
	public static void fixture(){

cars = new ArrayList<Car>();
Car car1=new Car(2801,1995,200001,"toyota","camry");
Car car2=new Car(2802,1995,200001,"toyota","camry");
Car car3=new Car(2800,1996,200001,"toyota","camry");
Car car4=new Car(2800,1995,200002,"toyota","camry");

cars.add(car1);
cars.add(car2);
cars.add(car3);
cars.add(car4);
}

private String[] carToStringArray(Car car){

String[] array={car.getMake(),car.getModel(),Integer.toString(car.getYear())};

return array;
}

@Test
public void VerifyCarEqualityWithMakeModelYear(){

String[] expected={"toyota","camry","1995"};
Car actual=new Car(2800,1995,200000,"toyota","camry");

assertArrayEquals(expected,carToStringArray(actual));

Car car5=new Car(2800,1995,200000,"toyota","camry");

assertArrayEquals(carToStringArray(car5),carToStringArray(actual));
}



	@Test
	public void lambdacomparingyear(){

		Map<Integer,Double> expected= new HashMap<>();
		expected.put(1995,2801.0);
		expected.put(1996,2800.0);

		Map<Integer,Double> avgPricebyYear=
		cars.stream().collect(collectingAndThen(
		groupingBy((Car car)->car.getYear(),
			summarizingDouble((Car car)->car.getPrice())),
		map->map.entrySet().stream().collect(toMap(entry->entry.getKey(),
			entry->entry.getValue().getAverage()))));

		assertEquals(expected,avgPricebyYear);


	}



}