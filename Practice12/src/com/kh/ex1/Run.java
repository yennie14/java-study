package com.kh.ex1;

import java.time.LocalDate;
import java.util.Scanner;

public class Run {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("주민번호 입력: ");
		String rrn = sc.nextLine();
		
		// 현재 연도
		int currentYear = LocalDate.now().getYear();
		
		// 앞자리
		if (rrn.length() != 14) {
			System.out.println("잘못 입력하였습니다.");
		} else { int year = Integer.parseInt(rrn.substring(0,2));
		
		// 주민번호 뒷자리 첫 번째 숫자
		char g = rrn.charAt(7);
		
		int birthYear = 0;
		String gender = "";
		
		if (g == '1' || g == '2') {
			birthYear = 1900 + year;
			
			if (g == '1') {
				gender = "남성";
			} else {
				gender = "여성";
			}
		} else if (g == '3' || g == '4') {
			birthYear = 2000 + year;
			
			if (g=='3') {
				gender = "남성";
			} else {
				gender = "여성";
			}
		
		} 
		
		// 나이 계산 (한국식 나이)
		int age = currentYear - birthYear +1;
		
		System.out.println(birthYear + "년생 출생 / 성별: " + gender + " / 나이: " + age + "세");
		}
		sc.close();
		
		}

}
