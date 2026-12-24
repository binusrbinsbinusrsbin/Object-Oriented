package hw12;

import java.time.Duration;

public class WithdrawRunnable implements Runnable{
	private BankAccount account;
  private volatile boolean done=false;
	
	public WithdrawRunnable(BankAccount account) {
		this.account = account;
	}

  public void setDone(){
    done=true;
  }
	
	public void run(){
  			for(int i = 0; i < 100; i++){

          if(done){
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
