package hw13;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

public class WithdrawRunnable implements Runnable{
	private BankAccount account;
  private AtomicBoolean done= new AtomicBoolean(false);
	
	public WithdrawRunnable(BankAccount account) {
		this.account = account;
	}

  public void setDone(){
    done.set(true);
  }
	
	public void run(){
  			for(int i = 0; i < 100; i++){

          if(done.get()){
            break;
          }
          account.withdraw(1);
        try{
				  Thread.sleep(1+(long)(Math.random()*10));
			  }
		catch(InterruptedException z){continue;}
	}
}
}
