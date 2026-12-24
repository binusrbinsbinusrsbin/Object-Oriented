package hw7;

import static hw7.PageviewAnalysis.*;
import java.time.LocalDate;
import java.util.Map;
import java.time.Duration;

public class LeastViewsByMonthRunnable implements Runnable {

	private final Map<LocalDate, Integer> viewsByDate;
	private Map<Integer, Integer> leastViewsByMonth;

	public LeastViewsByMonthRunnable(Map<LocalDate, Integer> viewsByDate) {
		this.viewsByDate = viewsByDate;
	}

	public void run() {
		try{
			leastViewsByMonth = groupingByMonth(viewsByDate);
			Thread.sleep( Duration.ofSeconds(1) );
		}
		catch(InterruptedException exception){}
	}

	public Map<Integer, Integer> getLeastViewsByMonth() {
		return leastViewsByMonth;
	}
}
