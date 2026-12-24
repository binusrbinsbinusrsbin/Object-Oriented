package hw17;



public class ThreeDimensionObserver implements Observer<StockEvent>{

	private String stockticker;
	private double quote;



	public void update(Observable<StockEvent> sender, StockEvent y){

        this.stockticker=y.ticker();
        this.quote=y.quote();
	}

	public String threeddisplayticker(){

		return stockticker;
	}


	public double threeddisplayquote(){

		return quote;
	}
}
