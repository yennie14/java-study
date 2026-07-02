package com.kh.ex1;

import java.util.Scanner;

public class Quiz1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// *5명의 학생 점수를 저장할 배열 선언 및 생성
		int[] score = new int[5];
		int sum = 0;
		
		for (int i = 0; i < score.length; i++) {
			System.out.print((i+1) + "번 학생 점수 입력 : ");
			score[i] = sc.nextInt();
		}
		
		for (int i = 0; i < score.length; i++) {
			sum += score[i];
		}
			
		double avg = (double)sum / score.length;
		
		System.out.println("\n총합 : " + sum + "점");
		System.out.println("평균 : " + avg + "점");
		sc.close();

	}

}
