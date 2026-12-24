package com.kh.collections;

import java.util.ArrayList;
import java.util.List;

import com.kh.inherit.practice.Student;

// alt + shift + o : import 정리(필요하면 추가 필요없으면 삭제)
public class Ex01 {
  public static void main(String[] args) {
    // 5명의 학생을 리스트에 추가하고 리스트의 사이즈를 출력해봅시다
    // <T> : 제네릭문법
    List<Student> list = new ArrayList<>();
    list.add(new Student("학생1", 0, 0, 0, 0, null));
    list.add(new Student("학생2", 0, 0, 0, 0, null));
    list.add(new Student("학생3", 0, 0, 0, 0, null));
    list.add(new Student("학생4", 0, 0, 0, 0, null));
    list.add(new Student("학생5", 0, 0, 0, 0, null));

    System.out.println(list);
    for(Student s : list){
      System.out.println(s);
    }
    
    System.out.println("전체학생수 : " + list.size());
    list.remove(3);
    System.out.println("전체학생수 : " + list.size());

  }
}
