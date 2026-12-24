package hw17;

public class TableObserver implements Observer<StockEvent>{

    private String ticker;
    private double quote;

    public void update(Observable<StockEvent> sender, StockEvent y){
        this.ticker=y.ticker();
        this.quote=y.quote();
    }

    public String tabledisplayticker(){
        return ticker;
    }

    public double tabledisplayquote(){
        return quote;
    }
}
