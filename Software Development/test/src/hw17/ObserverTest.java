package hw17;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class ObserverTest{

    @Test
    public void dataHandlerTest() throws InterruptedException {
    
        StockQuoteObservable observable = new StockQuoteObservable();
        
        ThreeDimensionObserver threeD = new ThreeDimensionObserver();
        LineChartObserver line = new LineChartObserver();
        TableObserver table = new TableObserver();

        observable.addObserver(line);
        observable.addObserver(threeD);
        observable.addObserver(table);

        DataHandlerRunnable[] handlers = new DataHandlerRunnable[10];
        Thread[] threads = new Thread[10];

        for(int i = 0; i < 10; i++){
            handlers[i] = new DataHandlerRunnable(observable, "ZYX");
            threads[i] = new Thread(handlers[i]);
            threads[i].start();
        }

        Thread.sleep(60);

        for(int i = 0; i < 10; i++){
            handlers[i].setDone();
            threads[i].interrupt();
        }

        for(int i = 0; i < 10; i++){
            threads[i].join();
            assertFalse(threads[i].isAlive());
        }
    }
}
