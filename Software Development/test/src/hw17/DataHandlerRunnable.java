package hw17;

import java.util.concurrent.atomic.AtomicBoolean;

public class DataHandlerRunnable implements Runnable{

    private String ticker;
    private StockQuoteObservable observable;
    private AtomicBoolean done = new AtomicBoolean(false);

    public DataHandlerRunnable(StockQuoteObservable observable, String ticker){
        this.observable = observable;
        this.ticker = ticker;
    }

    public void setDone(){
        done.set(true);
    }

    public void run(){
        while(true){
            if(done.get()){
                break;
            }
            observable.changeQuote(ticker, Math.random()*99);
            try{
                Thread.sleep(1+(long)(Math.random()*10));
            }
            catch(InterruptedException z){
                continue;
            }
        }
    }
}
