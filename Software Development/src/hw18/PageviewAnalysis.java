package hw18;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.minBy;
import static java.util.stream.Collectors.partitioningBy;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import static java.util.Map.Entry.comparingByKey;
import static java.util.Map.Entry.comparingByValue;


public class PageviewAnalysis{



	public static LocalDate parseDate(String dateText) {

		try {


			int month = Integer.parseInt(dateText.substring(0, 2));

			int dayOfMonth = Integer.parseInt(dateText.substring(3, 5));

			int year = Integer.parseInt(dateText.substring(6, 10));


			return LocalDate.of(year, month, dayOfMonth);


		}



		catch (RuntimeException error) {


			throw new RuntimeException("runtime exception" + dateText, error);



		}


	}




	public static Map<Integer, Integer> groupingByMonth(Map<LocalDate, Integer> viewsByDate) {



		Map<Integer, Integer> leastViewsByMonth = viewsByDate.entrySet().stream().parallel()
				.collect(groupingBy(
						entry -> entry.getKey().getMonthValue(),
						collectingAndThen(
								minBy(comparingByValue()),
								leastEntry -> leastEntry.get().getValue())));





		return leastViewsByMonth;
	}



	public static List<LocalDate> datesOver2900(Map<LocalDate, Integer> viewsByDate) {



		Map<Boolean, Map<LocalDate, Integer>> viewsPartitionedByThreshold = viewsByDate.entrySet().stream().parallel()
				.collect(partitioningBy(
						entry -> entry.getValue() > 2900,
						toMap(entry -> entry.getKey(), entry -> entry.getValue())));


		List<LocalDate> busyDates = viewsPartitionedByThreshold.get(true).entrySet().stream().parallel()
				.map(entry -> entry.getKey())
				.sorted()
				.collect(toList());


		return busyDates;

	}





	public static int countDaysWithReduce(Map<LocalDate, Integer> viewsByDate) {



		int dayCount = viewsByDate.entrySet().stream().parallel()
				.reduce(0,
						(result, entry) -> ++result,
						(finalResult, intermediateResult) -> finalResult+intermediateResult);



		return dayCount;
	}



}
