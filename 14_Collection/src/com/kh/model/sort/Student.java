package com.kh.model.sort;

public class Student implements Comparable<Student> {
	
	// * 학생 정보를 담을 객체 배열 선언 및 할당
	//	 - 학생 클래스 (Student)
	// --------------------------
	//	   - name:String
	//     - age:int
	//     - score:double
	// --------------------------
	//	   + Student()
	//	   + Student(name:String, age:int, score:double)
	//	   + getter/setter
	//	   + printInfo():void
	
	// 필드
	private String name;
	private int age;
	private double score;
	
	// 생성자
	public Student() {
		
	}
	
	public Student(String name, int age, double score) {
		super();
		this.name = name;
		this.age = age;
		this.score = score;
	}

	// getter, setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getScore() {
		return score;
	}
	public void setScore(double score) {
		this.score = score;
	}
	
	@Override
	public String toString() {
		return "Student [name : " + name + ", age : " + age + ", score : " + score + "]";
		
		
	}
	
	// 점수 기준으로 정렬 (내림차순)
	@Override
	public int compareTo(Student o) {
		
		return Double.compare(o.getScore(), this.score);
	}
	
	
	

}
