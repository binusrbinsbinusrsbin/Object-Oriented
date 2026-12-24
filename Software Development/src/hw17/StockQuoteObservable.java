package hw17;

import java.util.concurrent.ConcurrentHashMap;

public class StockQuoteObservable extends Observable<StockEvent>{

    private ConcurrentHashMap<String, Double> ticker = new ConcurrentHashMap<String, Double>();

    public void changeQuote(String t, double q){
        ticker.put(t, q);
        notifyObservers(new StockEvent(t, q));
    }
}
