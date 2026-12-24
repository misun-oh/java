package com.kh.collections;

import java.util.ArrayList;
import java.util.List;

import com.kh.inherit.practice.Student;

public class App {
  public static void main(String[] args) {
    // 타입을 지정하지 않으면 다 담을수 있는 리스트가 생성
    List list= new ArrayList<>();
    List<Object> list1= new ArrayList<>();

    if(list.isEmpty()){
      System.out.println("리스트가 비어 있습니다.");
    }

    boolean res = list.add("오미자");
    System.out.println("res : " + res);
    // 0번방에 학생을 추가
    list.add(0, new Student("학생1", 0, 0, 0, 0, null));
    // 0번방의 학생을 문자열로 변경
    list.set(0, "이미자");

    // 리스트 출력
    // 외부에서 타입을 지정 하게 되면 형변환을 하지 않고 사용할 수 있다
    for(Object obj : list){
      System.out.println(obj.toString());
      if(obj instanceof Student){
        Student stu = (Student) obj;
        stu.information();
      }
    }

    // 방의 길이(갯수)를 초과한 경우 오류 발생
    //list.add(9, new Student("학생2", 0, 0, 0, 0, null));
    System.out.println("방 길이 : " + list.size());


    System.out.println("=============================");
    Student s = new Student("이미자", 0, 0, 0, 0, null);
    Student s1 = new Student("오미자", 0, 0, 0, 0, null);
    Student s2 = new Student("아작자", 0, 0, 0, 0, null);

    List<Student> sList = new ArrayList<>();
    sList.add(s);
    sList.add(s1);
    sList.add(s2);

    // 인덱스로 삭제시 해당 방에 있는 요소가 반환
    // 인덱스를 초과시 오류가 발생
    Student ss = sList.remove(0);
    // 요소로 삭제시 삭제여부가 boolean타입으로 반환된다
    boolean removeRes = sList.remove(s2);
    sList.clear();
    

    System.out.println(sList);
    System.out.println(sList.isEmpty());
    System.out.println("=============================");

    sList.add(s);
    sList.add(s1);
    sList.add(s2);
    System.out.println(sList.get(0));
    System.out.println(sList.get(1));
    System.out.println(sList.get(2));
    System.out.println(sList.contains(s));
    System.out.println("============================");


    // 배열의 단점을 극복하기 위해 나온 자료구조
    // 자료구조 : 데이터를 효율적으로 저장하고 관리하고 접근하기 위해서 정한 형식과 규칙의 모음
    List<Student> students = new ArrayList<>();
    students.add(new Student("학생1", 0, 0, 0, 0, null));
    students.add(new Student("학생2", 0, 0, 0, 0, null));
    students.add(new Student("학생3", 0, 0, 0, 0, null));
    students.add(new Student("학생4", 0, 0, 0, 0, null));

  }
}
