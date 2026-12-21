package com.kh.inherit.practice;

import java.io.StreamCorruptedException;

import com.bmi.util.ScannerUtil;

public class Student extends Person{
  
  public Student() {}

  public Student(String name, int age, double height, double weight, int grade, String major) {
    // 부모의 생성자를 호출
    super(age, height, weight);

    this.grade = grade;
    this.major = major;

    // 부모 필드에 접근하기 
    // 접근제한자를 protected로 지정한 경우 상속관계에서 접근을 허용한다
    super.name = name;
    // private으로 선언한 필드는 해당 클래스 내부에서만 접근 할 수 있다
    // super.age = 10;
  }
  
  private int grade;
  private String major;
  
  
  @Override
  public String information() {
    // 필드의 정보를 문자열로 반환
    // 부모의 information메서드를 호출 하여 부모의 정보를 반환 받고
    // 학생 필드의 정보를 추가해서 문자열을 연결하여 반환
    return super.information() + " \t %s \t %d".formatted(major, grade);
  }

  public static void main(String[] args) {
    Student[] stuArr = new Student[3];
    stuArr[0] = new Student("홍길동", 20, 178.20, 70.0, 1, "정보시스템공학과");
    stuArr[1] = new Student("김말똥", 21, 187.30, 80.0, 2, "경영학과");
    stuArr[2] = new Student("강개순", 23, 167.0, 45, 3, "정보통신공학과");

    for(Student stu : stuArr){
      System.out.println( stu.information() );
    }

    // 학생을 추가 하시겠습니까? y -> 학생의 정보를 입력 받기
    // String res = ScannerUtil.getString("학생을 추가 하시겠습니까?");
  }
}
