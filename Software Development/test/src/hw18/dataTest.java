package hw18;

import static hw18.PageviewAnalysis.*;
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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.TreeMap;
import java.time.LocalDate;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.minBy;
import static java.util.stream.Collectors.partitioningBy;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.toMap;
import static java.util.Map.Entry.comparingByKey;
import static java.util.Map.Entry.comparingByValue;

	public class dataTest{

		/*
		@BeforeAll
		public static void fixture(){


		}
		*/


		@Test
		public void printResults(){



			Path csvPath = Paths.get("parking-tickets-portal-web-statistics-clean.csv");


			Map<LocalDate, Integer> viewsByDate;


			try (Stream<String> lines = Files.lines(csvPath)) {

				viewsByDate = lines.parallel()
					.map(line -> line.split(","))
					.collect(toMap(
							fields -> parseDate(fields[0]),
							fields -> Integer.parseInt(fields[1])));
			}
			catch (IOException ex) {
				throw new RuntimeException("FILE fail" + csvPath, ex);
			}

			Map<Integer, Integer> monthlyTotals = groupingByMonth(viewsByDate);
			List<LocalDate> busyDates = datesOver2900(viewsByDate);
			int dayCount = countDaysWithReduce(viewsByDate);

			System.out.println("data: " + viewsByDate.size());
			System.out.println();

			System.out.println("least pageviews by month");


			monthlyTotals.entrySet().stream()
				.sorted(comparingByKey())
				.forEach(entry -> System.out.println(
						"Month " + String.format("%02d", entry.getKey()) + ": " + entry.getValue()));



			System.out.println();

			System.out.println("dates with more than 2900 pageviews");

			System.out.println(busyDates);
			System.out.println();

			System.out.println("number of days in the data");
			System.out.println("Days: " + dayCount);

			assertEquals(viewsByDate.size(), dayCount);

	}

}
