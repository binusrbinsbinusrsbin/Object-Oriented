package hw8;


public class RunnablePrimeFactorizer extends PrimeFactorizer implements Runnable{


	public RunnablePrimeFactorizer(long dividend){
		super(dividend);
	}
	
	public void run(){
		generatePrimeFactors();
	}


}
