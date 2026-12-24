package hw7;

import static hw7.PageviewAnalysis.*;
import static java.util.Map.Entry.comparingByKey;
import static java.util.stream.Collectors.toMap;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;

public class dataTest {

	@Test
	public void printResults() throws InterruptedException{

		Path csvPath = Paths.get("parking-tickets-portal-web-statistics-clean.csv");

		Map<LocalDate, Integer> viewsByDate;

		try (Stream<String> lines = Files.lines(csvPath)) {

			viewsByDate = lines
					.map(line -> line.split(","))
					.collect(toMap(
							fields -> parseDate(fields[0]),
							fields -> Integer.parseInt(fields[1])));
		}
		catch (IOException ex) {
			throw new RuntimeException("File fail " + csvPath, ex);
		}

		LeastViewsByMonthRunnable monthlyRunnable = new LeastViewsByMonthRunnable(viewsByDate);
		BusyDatesRunnable busyDatesRunnable = new BusyDatesRunnable(viewsByDate);
		DayCountRunnable dayCountRunnable = new DayCountRunnable(viewsByDate);

		Thread monthlyThread = new Thread(monthlyRunnable);
		Thread busyDatesThread = new Thread(busyDatesRunnable);
		Thread dayCountThread = new Thread(dayCountRunnable);

		monthlyThread.start();
		busyDatesThread.start();
		dayCountThread.start();



		monthlyThread.join();
		busyDatesThread.join();
		dayCountThread.join();




		Map<Integer, Integer> monthlyTotals = monthlyRunnable.getLeastViewsByMonth();
		List<LocalDate> busyDates = busyDatesRunnable.getBusyDates();
		int dayCount = dayCountRunnable.getDayCount();

		System.out.println("DATA: " + viewsByDate.size());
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



		assertEquals(groupingByMonth(viewsByDate), monthlyTotals);
		assertEquals(datesOver2900(viewsByDate), busyDates);
		assertEquals(viewsByDate.size(), dayCount);



	}



}
