package com.kh.ex1;

public class Dog implements Animal, Baby {
	/*
	 	void move();
	 	void eat();
	 	void makeSound();
	 */
	
	// * 오버라이딩 조건 : 메소드명 동일 / 매개변수 정보 동일 / 반환형 동일
	public void move() {
		System.out.println("네 발로 걸어갑니다,,,");
	}
	
	@Override
	public void makeSound() {
		System.out.println("멍멍멍멍멍!!!!!!!!!!왈왈왈왈왈!!!!!!!그르릉..그르르르느르름...망망망망!!!!!월월월!!!!그르으그르으으릉...");
	}
	
	@Override
	public void eat() {
		System.out.println("고기를 먹습니다..");
	}

}
