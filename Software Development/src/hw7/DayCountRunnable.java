package hw7;

import static hw7.PageviewAnalysis.*;
import java.time.LocalDate;
import java.util.Map;
import java.time.Duration;

public class DayCountRunnable implements Runnable {

	private final Map<LocalDate, Integer> viewsByDate;
	private int dayCount;

	public DayCountRunnable(Map<LocalDate, Integer> viewsByDate) {
		this.viewsByDate = viewsByDate;
	}

	public void run() {
		try{
			dayCount = countDaysWithReduce(viewsByDate);
			Thread.sleep( Duration.ofSeconds(1) );
		}
		catch(InterruptedException exception){}
	}

	public int getDayCount() {
		return dayCount;
	}
}
