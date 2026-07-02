package com.kh.ex2.run;

import com.kh.ex2.model.vo.Book;

public class Run {

	public static void main(String[] args) {
		Book b1 = new Book("객체지향의 사실과 오해", "조영호", "위키북스", 25000, 0.1);
		Book b2 = new Book("클린 코드","로버트 C. 마틴","인사이트",38000,0.15);
		Book b3 = new Book("실용주의 프로그래머","앤드류 헌트, 데이비드 토마스","인사이트",38000,0.15);
		
//		p1.setTitle("객체지향의 사실과 오해");
//		p1.setAuthor("조영호");
//		p1.setPublisher("위키북스");
//		p1.setPrice(25000);
//		p1.setDiscountRate(0.1);
		
//		p2.setTitle("클린 코드");
//		p2.setAuthor("로버트 C. 마틴");
//		p2.setPublisher("인사이트");
//		p2.setPrice(38000);
//		p2.setDiscountRate(0.15);
		
//		p3.setTitle("실용주의 프로그래머");
//		p3.setAuthor("앤드류 헌트, 데이비드 토마스");
//		p3.setPublisher("인사이트");
//		p3.setPrice(35000);
//		p3.setDiscountRate(0.15);
		
		b1.inform();
		b2.inform();
		b3.inform();

	}

}
