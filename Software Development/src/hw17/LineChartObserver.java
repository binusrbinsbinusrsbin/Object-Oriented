package hw17;

public class LineChartObserver implements Observer<StockEvent>{

	private String stockticker;
	private double quote;



	public void update(Observable<StockEvent> sender, StockEvent y){

        this.stockticker=y.ticker();
        this.quote=y.quote();
	}

	public String linedisplayticker(){

		return stockticker;
	}


	public double linedisplayquote(){

		return quote;
	}
}
