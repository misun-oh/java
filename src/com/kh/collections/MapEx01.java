package com.kh.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.kh.inherit.practice.Student;

public class MapEx01 {
  public static void main(String[] args) {
    // 키=값 형태로 데이터를 보관
    // 키의 타입, 값의 타입
    // 키는 중복되지 않는다
    // Map<키의타입, 값의 타입>
    // p658
    Map<String, Student> map = new HashMap<>();
    map.put("s001", new Student("이미자", 0, 0, 0, 0, null));
    map.put("s002", new Student("오미자", 0, 0, 0, 0, null));
    map.put("s003", new Student("아직자", 0, 0, 0, 0, null));

    System.out.println(map);

    Student s = map.get("s002");
    System.out.println("s : " + s);
    System.out.println(map.containsKey("s003"));
    System.out.println(map.size());
    System.out.println("=====================");
    // 학생 제거
    map.remove("s002");
    // 키의 목록
    Set<String> keys = map.keySet();
    System.out.println(keys);
    
    for(String key :keys){
      // 키값으로 value를 꺼내옴
      Student value = map.get(key);
      System.out.println(value);
    }
   
    System.out.println("=========================");
    Map<Integer, Student> map1 = new HashMap<>();
    map1.put(1, new Student("오미자", 0, 0, 0, 0, null));
    // 중복된 경우 덮어쓰기
    map1.put(1, new Student("이미자", 0, 0, 0, 0, null));
    System.out.println(map1);
  }
}
