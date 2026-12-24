package hw13; 

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeOptimisticBankAccount implements BankAccount{
	private double balance = 0;
	private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

	public void deposit(double amount){
		lock.writeLock().lock();
		try{
			System.out.println("Lock obtained");
			System.out.print("Current balance (d): " + balance);
			balance = balance + amount;
			System.out.println(", New balance (d): " + balance);
		}finally{
			lock.writeLock().unlock();
			System.out.println("Lock released");
		}
	}
	
	public void withdraw(double amount){
		lock.writeLock().lock();
		try{
			System.out.println("Lock obtained");
			System.out.print("Current balance (w): " + balance);
			balance = balance - amount;
			System.out.println(", New balance (w): " + balance);
		}finally{
			lock.writeLock().unlock();
			System.out.println("Lock released");
		}
	}

	public double getBalance() { 
    lock.readLock().lock();
    try{return this.balance; }
    finally{lock.readLock().unlock();}
  }


	/*
	public static void main(String[] args){
		ThreadSafeBankAccount bankAccount = new ThreadSafeBankAccount();		
		new Thread( new DepositRunnable(bankAccount) ).start();
		new Thread( new WithdrawRunnable(bankAccount) ).start();
	}
  */




}
