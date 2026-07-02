package com.kh.ex2.run;

import java.util.Scanner;

import com.kh.ex2.BankAccount;
import com.kh.ex2.NotEnoughBalanceException;

public class Run {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		BankAccount ba = new BankAccount(10000);
		
		System.out.println("=== 신한은행 출금 시스템 ===");
		
		System.out.println("현재 잔액: " + ba.getBalance() + "원");
		
		System.out.print("출금 시도 금액: ");
		int amount = sc.nextInt();

		 try {
			 ba.withdraw(amount);

	        } catch (NotEnoughBalanceException e) {
	            System.out.println(e.getMessage());
	            System.out.println("부족한 금액: " + e.getShortfallAmount());
		
		System.out.println("=== 거래가 종료되었습니다 ===");

	        }
		 sc.close();
	}

}
