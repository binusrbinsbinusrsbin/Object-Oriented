package hw13;

import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class threadTest{

	@Test
	public void TerminationTest() throws InterruptedException {
		ThreadSafeOptimisticBankAccount account = new ThreadSafeOptimisticBankAccount();

		DepositRunnable[] deposits = new DepositRunnable[10];
		WithdrawRunnable[] withdraws = new WithdrawRunnable[10];
		BalanceRunnable[] balances = new BalanceRunnable[10];
		Thread[] depositThreads = new Thread[10];
		Thread[] withdrawThreads = new Thread[10];
		Thread[] balanceThreads = new Thread[10];

		for(int i = 0; i < 10; i++){
			deposits[i] = new DepositRunnable(account);
			withdraws[i] = new WithdrawRunnable(account);
			balances[i] = new BalanceRunnable(account);

			depositThreads[i] = new Thread(deposits[i]);
			withdrawThreads[i] = new Thread(withdraws[i]);
			balanceThreads[i] = new Thread(balances[i]);

			depositThreads[i].start();
			withdrawThreads[i].start();
			balanceThreads[i].start();
		}

		Thread.sleep(60);

		for(int i = 0; i < 10; i++){

			deposits[i].setDone();
			withdraws[i].setDone();
			balances[i].setDone();

			depositThreads[i].interrupt();
			withdrawThreads[i].interrupt();
			balanceThreads[i].interrupt();
		}

		for(int i = 0; i < 10; i++){
			depositThreads[i].join();
			withdrawThreads[i].join();
			balanceThreads[i].join();
			assertFalse(depositThreads[i].isAlive());
			assertFalse(withdrawThreads[i].isAlive());
			assertFalse(balanceThreads[i].isAlive());
		}
	}
}
