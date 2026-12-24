package hw2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.junit.jupiter.api.BeforeAll;
import java.util.stream.Stream;
import java.util.List;
import java.util.stream.Collectors;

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
	public void lambdacomparingmiles(){


/*

		int[] expected = {200001,200001,200001,200002};

		Collections.sort(cars,Comparator.comparing((Car car)->car.getMileage()));

		int[] actual = new int[4];

		actual[0]=cars.get(0).getMileage();
		actual[1]=cars.get(1).getMileage();
		actual[2]=cars.get(2).getMileage();
		actual[3]=cars.get(3).getMileage();

		assertArrayEquals(expected,actual);

*/

		int[] expected = {200001,200001,200001,200002};

		List<Car> sortedCars=cars.stream()
			.sorted(Comparator.comparing((Car car)->car.getMileage()))
			.collect(Collectors.toList());


		int[] actual = new int[4];

		actual[0]=sortedCars.get(0).getMileage();
		actual[1]=sortedCars.get(1).getMileage();
		actual[2]=sortedCars.get(2).getMileage();
		actual[3]=sortedCars.get(3).getMileage();

		assertArrayEquals(expected,actual);

	}

	@Test
	public void lambdacomparingdominations(){


/*

		int[] expected = {0,1,1,2};

		cars.get(0).setdomcount(cars);
		cars.get(1).setdomcount(cars);
		cars.get(2).setdomcount(cars);
		cars.get(3).setdomcount(cars);

		Collections.sort(cars,Comparator.comparing((Car car)->car.getdomcount()));

		int[] actual = new int[4];

		actual[0]=cars.get(0).getdomcount();
		actual[1]=cars.get(1).getdomcount();
		actual[2]=cars.get(2).getdomcount();
		actual[3]=cars.get(3).getdomcount();

		assertArrayEquals(expected,actual);

*/

		int[] expected = {0,1,1,2};

		cars.get(0).setdomcount(cars);
		cars.get(1).setdomcount(cars);
		cars.get(2).setdomcount(cars);
		cars.get(3).setdomcount(cars);

		List<Car> sortedCars=cars.stream()
			.sorted(Comparator.comparing((Car car)->car.getdomcount()))
			.collect(Collectors.toList());


		int[] actual = new int[4];

		actual[0]=sortedCars.get(0).getdomcount();
		actual[1]=sortedCars.get(1).getdomcount();
		actual[2]=sortedCars.get(2).getdomcount();
		actual[3]=sortedCars.get(3).getdomcount();

		assertArrayEquals(expected,actual);


	}

	@Test
	public void lambdacomparingprice(){

/*

		int[] expected = {2800,2800,2801,2802};

		Collections.sort(cars,Comparator.comparing((Car car)->car.getPrice()));

		int[] actual = new int[4];

		actual[0]=(int)cars.get(0).getPrice();
		actual[1]=(int)cars.get(1).getPrice();
		actual[2]=(int)cars.get(2).getPrice();
		actual[3]=(int)cars.get(3).getPrice();

		assertArrayEquals(expected,actual);

*/

		int[] expected = {2800,2800,2801,2802};

		List<Car> sortedCars=cars.stream()
			.sorted(Comparator.comparing((Car car)->car.getPrice()))
			.collect(Collectors.toList());


		int[] actual = new int[4];

		actual[0]=(int)sortedCars.get(0).getPrice();
		actual[1]=(int)sortedCars.get(1).getPrice();
		actual[2]=(int)sortedCars.get(2).getPrice();
		actual[3]=(int)sortedCars.get(3).getPrice();

		assertArrayEquals(expected,actual);

	}

	@Test
	public void lambdacomparingyear(){


/*

		int[] expected = {1996,1995,1995,1995};

		Collections.sort(cars,Comparator.comparing((Car car)->car.getYear()));
		Collections.reverse(cars);

		int[] actual = new int[4];

		actual[0]=cars.get(0).getYear();
		actual[1]=cars.get(1).getYear();
		actual[2]=cars.get(2).getYear();
		actual[3]=cars.get(3).getYear();

		assertArrayEquals(expected,actual);

*/

		int[] expected = {1996,1995,1995,1995};

		List<Car> sortedCars=cars.stream()
			.sorted(Comparator.comparing((Car car)->car.getYear()))
			.collect(Collectors.toList());

		Collections.reverse(sortedCars);

		int[] actual = new int[4];

		actual[0]=sortedCars.get(0).getYear();
		actual[1]=sortedCars.get(1).getYear();
		actual[2]=sortedCars.get(2).getYear();
		actual[3]=sortedCars.get(3).getYear();

		assertArrayEquals(expected,actual);

	}
}