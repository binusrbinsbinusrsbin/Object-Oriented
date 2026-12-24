package hw11;


public class RunnableCancellablePrimeFactorizer extends RunnablePrimeFactorizer {
	private volatile boolean done = false;

	
	public RunnableCancellablePrimeFactorizer(long dividend) {
		super(dividend);
	}
	
	public void setDone(){
    done = true;
	}

	public void generatePrimeFactors(){
	
	
	
			long divisor = 2;
	    while( dividend != 1 && divisor <= getTo() ){
	    


	        if(done){
	          this.factors.clear();
	          break;
	        }
	    
		      if(dividend % divisor == 0) {
		          factors.add(divisor);
		          dividend /= divisor;
		      }
		      else {
		    	  if(divisor==2){ divisor++; }
		    	  else{ divisor += 2; }
		      }
		    
		    try{Thread.sleep(75);}
        catch(InterruptedException z){
          continue;}
		    
		}
	
	/*
	
		for (long n = 2; n <= dividend; n++) {
			// Stop generating prime numbers if done==true
			
			lock.lock();
			
			try{
			  if(done){
				  //System.out.println("Stopped generating prime numbers.");
				  this.factors.clear();
				  break;  
			  }
			  if( isPrime(n) ){ this.primes.factor(n); }
			}
			finally{ lock.unlock(); }
			
			*/
			
			
		}
	
	
/*

	public static void main(String[] args) {
		RunnableCancellablePrimeGenerator gen = new RunnableCancellablePrimeGenerator(1,100);
		Thread thread = new Thread(gen);
		thread.start();
		gen.setDone();
		try {
			thread.join();
			gen.getPrimes().forEach( (Long prime)-> System.out.print(prime + ", ") );
			System.out.println("\n" + gen.getPrimes().size() + " prime numbers are found.");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
*/
	
}
