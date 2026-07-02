package com.kh;

import java.util.Scanner;

public class B_Switch {
	/*
	 * * 조건문 switch
	 * : 동등 비교를 통해 흐름을 제어
	 * 
	 * [표현법]
	 * 			switch (비교대상) {
	 * 				case 값1:
	 * 					// 비교대상 == 값1 일 때 실행할 내용
	 * 					break;
	 * 				case 값2:
	 * 					// 비교대상 == 값2 일 때 실행할 내용
	 * 					break;
	 * 				...
	 * 				default:
	 * 					// 모든 case에 해당하지 않을 때 실행할 내용
	 * 					break;
	 * 			}
	 */

	public static void main(String[] args) {
		//method1();
		method2();

	}

	public static void method1() {
		/* 정수를 입력 받아 아래 조건에 맞게 출력
		 * 
		 * 1: 빨간색
		 * 2: 노란색
		 * 3: 초록색
		 * 그 외: 검은색
		 */
		Scanner sc = new Scanner(System.in);
		
		System.out.print("1 ~ 3 사이의 정수를 입력하세요 : ");
		int num = sc.nextInt();
		
		switch (num) {
		case 1:
			System.out.println("red"); 
			break;
		case 2:
			System.out.println("yellow"); 
			break;
		case 3:
			System.out.println("green"); 
			break;
		default:
			System.out.println("black"); 
			break;
		}
		
		sc.close();
	}
	
	public static void method2() {
		// 02_Operator 프로젝트 D_Ternary 클래스의
		//	method2() 내용을 switch 를 사용해보자
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("다음과 같이 입력 시 연산 결과를 확인할 수 있습니다.");
		System.out.println("예) 10 20 + => 10+20=30 의 결과 확인");
		System.out.print(" : ");
		// 버퍼 :
		int n1 = sc.nextInt();		// 버퍼 : 10 20 +\n, n1 = 10
		// 버퍼 : 20 + \n
		int n2 = sc.nextInt();		// 버퍼 : 20 +\n, n2 = 20
		// 버퍼 : +\n
		char op = sc.next().charAt(0); // 버퍼 : +\n, op = + // "+" -> '+'
		
		int r1 = n1 + n2;
		int r2 = n1 - n2;
		int r3 = n1 * n2;
		int r4 = n1 / n2;
		int r5 = n1 % n2;
		
		switch (op) {
		case '+':
			System.out.printf("%d + %d = %s", n1, n2, r1);
			break;
		case '-':
			System.out.printf("%d - %d = %s", n1, n2, r2); 
			break;
		case '*':
			System.out.printf("%d * %d = %s", n1, n2, r3);
			break;
		case '/':
			System.out.printf("%d / %d = %s", n1, n2, r4);
			break;
		case '%':
			System.out.printf("%d %% %d = %s", n1, n2, r5);
			break;
		default:
			System.out.println("입력이 잘못되었습니다."); 
			break;
		}
	
		sc.close();
		
	}
}
