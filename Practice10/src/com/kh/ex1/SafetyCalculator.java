package com.kh.ex1;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SafetyCalculator {
	
	public void method1() {
	
		Scanner sc = new Scanner(System.in);
	
		System.out.print("첫 번째 정수를 입력하세요: ");
		int n1 = sc.nextInt();
	
		System.out.print("두 번째 정수를 입력하세요: ");
		int n2 = sc.nextInt();
		
		System.out.println("나눗셈 결과: " + (n1 / n2));
		
		sc.close();
	}
	
	public static void main(String[] args) {
		System.out.println("=== 안전한 나눗셈 계산기 ===");
		
		SafetyCalculator s = new SafetyCalculator();
		
		try {
			s.method1();
			} catch(ArithmeticException e) {
				System.out.println("[예외 발생] 0으로 나눌 수 없습니다. 다시 시도해 주세요.");
			
			} catch (InputMismatchException e) {
				System.out.println("[예외 발생] 숫자만 입력할 수 있습니다.");
			}
			
			System.out.println("프로그램이 안전하게 종료되었습니다.");
		
		
	}

}
