package hw10;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
  public void cancelledwithNoPrimes() throws InterruptedException{
  
  
  
    RunnableCancellablePrimeGenerator gen= new RunnableCancellablePrimeGenerator(1,999999999L);
    Thread thread =new Thread(gen);
    thread.start();
    gen.setDone();
    thread.join();
    
    assertTrue(gen.getPrimes().isEmpty());
  
  
  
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
    public void cancelledwithNoFactors() throws InterruptedException{
  
  
  
    RunnableCancellablePrimeFactorizer gen= new RunnableCancellablePrimeFactorizer(999999999L);
    Thread thread =new Thread(gen);
    thread.start();
    gen.setDone();
    thread.join();
    
    assertTrue(gen.getPrimeFactors().isEmpty());
  
  }

}
