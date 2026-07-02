package com.kh.run;

import java.util.HashMap;
import java.util.Map;

import com.kh.model1.Student;

public class MapRun {

	public static void main(String[] args) {
		// 선언 및 생성
		Map<String, Student> map = new HashMap<>();
		
		// 데이터 추가 : put(키값, 밸류값)
		map.put("김예원", new Student("김예원", 20, 98.9));
		map.put("임수진", new Student("임수진", 20, 92.5));
		map.put("김민아", new Student("김민아", 20, 95.8));
		
		// 데이터 조회 : get(키값) : 밸류값
		Student s = map.get("김민아");
		// 조회 성공 시 데이터 출력, 실패 시 "해당 데이터가 없습니다" 출력
		if (s != null) {
			System.out.println(s);
		} else {
			System.out.println("해당 데이터가 없습니다.");
		}
		
		// * entrySet 사용하여 조회 => 전체 순회
		for(Map.Entry<String, Student> entry : map.entrySet()) {
			System.out.println( "key: " + entry.getKey()
								+ " value: " + entry.getValue());
		}

	}

}
