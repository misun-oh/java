package com.kh.collections;

import com.kh.inherit.practice.Student;

public class Generics {
  public static void main(String[] args) {
    Box box = new Box();

    //box.setContent("안녕");
    box.setContent(new Student());
    // 명시적(강제)형변환시 캐스팅 오류가 발생할 수 있다
    // java.lang.ClassCastException
    // 타입의 안전성이 깨진다
    String str = (String)box.getContent();
    System.out.println(str);

    System.out.println("==========================");

    // 학생을 담는 박스
    GenericBox<Student> gBox = new GenericBox<>();
    //gBox.setContent(""); // 컴파일 오류
    gBox.setContent(new Student());

    // 정수를 담는 박스
    GenericBox<Integer> iBox = new GenericBox<>();


  }
}
