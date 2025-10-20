package org.example;

import java.math.BigDecimal;

public class Main {
	
	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount(BigDecimal.valueOf(25000), accountNum: "ACC-01");
		Runnable statementGenerate = new StatementGenerator(bankAccount);
		Thread statementGenerateThread = new Thread(statementGenerate, name: "Statement Thread");
		statementGenerateThread.start();
		
			//The thread which calls the join() goes into WAITING state until
			//thread on which join() called completes the execution. (Otherwise the thread has to died out)
			
			// Q : - Which thread calls the join() ?
			// A : - main thread
			// main thread calls the join() as a result main thread will go into the WAITING state.
			// until the statementGenerateThread completes the execution.
		statementGenerateThread.join();
		
		Thread cmw = new Thread(new org.example.CMW(bankAccount), name: "Career Minded Wife Thread");
		// cmw thread enters the NEW state.
		System.out.println("The current state of the Career Minded Wife is " + cmw.getState());
		cmw.start();
		System.out.println("The current state of the Career Minded Wife after calling the start() " + cmw.getState());
	}
}
