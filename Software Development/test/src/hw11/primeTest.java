package hw11;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;
import java.util.List;

public class primeTest{

	@Test
	public void primes50() throws InterruptedException{
	
    RunnableCancellablePrimeGenerator gen=new RunnableCancellablePrimeGenerator(1,50);
    Thread thread = new Thread(gen);
    thread.start();
    thread.join();
    
    List<Long> expected=List.of(2L, 3L, 5L, 7L, 11L, 13L, 17L, 19L, 23L, 29L, 31L, 37L, 41L, 43L, 47L);
    assertEquals(expected, gen.getPrimes());

	}

  @Test
  public void ThreadStopPrimes() throws InterruptedException{
  
    RunnableCancellablePrimeGenerator gen= new RunnableCancellablePrimeGenerator(1,999999999L);
    Thread thread =new Thread(gen);
    thread.start();
    Thread.sleep(75);
    gen.setDone();
    thread.interrupt();
    thread.join();
    assertTrue(gen.getPrimes().isEmpty());
    assertFalse(thread.isAlive());
  
  }
  
	@Test
	public void factors168() throws InterruptedException{
	
    RunnableCancellablePrimeFactorizer gen=new RunnableCancellablePrimeFactorizer(168);
    Thread thread = new Thread(gen);
    thread.start();
    thread.join();
    
    List<Long> expected=List.of(2L, 2L,2L,3L,7L);
    assertEquals(expected, gen.getPrimeFactors());


	}
	
	  @Test
    public void ThreadStopFactor() throws InterruptedException{
  
  
  
    RunnableCancellablePrimeFactorizer gen= new RunnableCancellablePrimeFactorizer(998244353L);
    Thread thread =new Thread(gen);
    thread.start();
    Thread.sleep(75);
    gen.setDone();
    thread.interrupt();
    thread.join();
    assertFalse(thread.isAlive());
    assertTrue(gen.getPrimeFactors().isEmpty());
  
  }

}
