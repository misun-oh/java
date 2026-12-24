package com.kh.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.kh.inherit.practice.Employee;
import com.kh.inherit.practice.Student;

public class MapEx03 {
  public static void main(String[] args) {
    // 문제 5. HashMap으로 학번 조회
    // Map<String, Student>을 만들어 학생 3명을 put()으로 저장하세요("S001"~"S003"). get("S002")로 특정 학생을 조회해서 이름을 출력하고, 
    // containsKey("S999")로 없는 학번을 확인한 결과도 출력하세요.
    
    // 키=값, 키는 중복안됨, 중복된 키값이 다시 입력되면 덮어쓰기
    // <K, V> : 제네릭 - 외부에서 클래스 내부에 사용될 타입을 전달!
    // K : 키의 타입, V : 값의 타입
    Map<String, Student> map = new HashMap<>();
    map.put("S001", new Student("이하나", 0, 0, 0, 0, null));
    map.put("S002", new Student("이두울", 0, 0, 0, 0, null));
    map.put("S003", new Student("이셋", 0, 0, 0, 0, null));
    //map.put(123, "");

    Student student = map.get("S002");
    System.out.println(student);
    System.out.println(map);

    // 문제 6. HashMap 전체 순회
    // 문제 5의 Map을 keySet()을 이용해 순회하면서 "학번 - 이름" 형식으로 모든 학생 정보를 출력하세요.
    Set<String> keys = map.keySet();
    System.out.println("keys" + keys);
    for(String key : keys){
      // map에 있는 value를 꺼내서 (get) 출력
      Student s = map.get(key);
      System.out.println(s);
    }

    System.out.println("==============================");
    Map<String, Employee> empMap = new HashMap<>();
    for(int i = 0;i<10;i++){
      empMap.put("e00"+i, new Employee("사원"+i, 0, 0, 0, 0, null));
    }

    System.out.println(empMap);

    // 문제 7. 다양한 종류의 객체를 저장 할수 있는 Map을 만들고 학생 목록과 사원 목록을 저장 해보기
    List<Student> studentList = new ArrayList<>();
    studentList.add(new Student("학생1", 0, 0, 0, 0, null));
    studentList.add(new Student("학생2", 0, 0, 0, 0, null));

    // empList를 생성하고 2명의 사원을 담기
    List<Employee> empList = new ArrayList<>();
    empList.add(new Employee("사원1", 0, 0, 0, 0, null));
    empList.add(new Employee("사원2", 0, 0, 0, 0, null));

    Map<String, Object> 맵 = new HashMap<>();
    맵.put("studentList", studentList);
    맵.put("empList", empList);
    System.out.println("=======================================");
    // 리스트의 toString메서드는 요소의 toString메서드를 호출해서 []안에 담아줌
    // 맵의 toString메서드는 요소의 toString메서드를 호출해서 {}안에 담아줌

    //.toString() 메서드는 Object 의 메서드(패키지를 포함한주소@16진수숫자)
    // -> 부모가 가진 메서드 재정의 
    // -> 롬복의 어노테이션을 이용해서 toString 메서드 재정의 -> 필드의 값이 출력됨
    System.out.println(맵.toString());

  }
}
