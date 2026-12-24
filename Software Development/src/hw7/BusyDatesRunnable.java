package hw7;

import static hw7.PageviewAnalysis.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.time.Duration;


public class BusyDatesRunnable implements Runnable {

	private final Map<LocalDate, Integer> viewsByDate;
	private List<LocalDate> busyDates;

	public BusyDatesRunnable(Map<LocalDate, Integer> viewsByDate) {
		this.viewsByDate = viewsByDate;
	}


	public void run() {
		try{
			busyDates = datesOver2900(viewsByDate);
			Thread.sleep( Duration.ofSeconds(1) );
		}
		catch(InterruptedException exception){}
	}

	public List<LocalDate> getBusyDates() {
		return busyDates;
	}
}
