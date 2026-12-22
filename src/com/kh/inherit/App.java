package com.kh.inherit;

import java.util.Arrays;

import com.bmi.util.ScannerUtil;
import com.kh.inherit.practice.Employee;

public class App {
  public static void main(String[] args) {
    // 사원1
    Employee emp = new Employee("박보검", 28, 180.3, 72.0, 10000000, "영업부");
    // 객체가 가지고 있는 toString메서드가 호출됨
    System.out.println(emp.toString()); // toString메서드가 호출 
    System.out.println(emp); // toString메서드가 호출 
    System.out.println("==============================");
    // Object.toString : System.out.println시 호출되는 메서드
    // 기본은 패키지이름을 포함한 클래스@주소
    // 자식이 재정의 해서 사용 -> 롬복의 @ToString을 이용하면 필드의 값을 출력할수 있도록 재정의

    

    // 10명의 사원을 기록할 객체 배열을 선언
    // Employee가 들어가수 있는 방을 10개 만듬..
    Employee[] empArr = new Employee[5];

    // 2명 사원을 등록 -> 데이터 참고
    empArr[0] = emp;
    empArr[1] = new Employee("강동원", 40, 182, 76, 20000000, "기획부");

    // 배열의 내용을 출력
    // 향샹된 for문 : 반복이 가능한 데이터타입의 요소를 모두 순회 하며 변수에 저장하고 코드블럭을 실행
    for(Employee e : empArr){
      // 만약 null이면 반복문 탈출
      if(e == null){
        break;
      }
      System.out.println(e);
    }
    System.out.println("=======================");

    int n=2;
    
    while (true) {
      
      // 사원정보를 입력 받아서 새로운 사원을 등록
      // 이름, 나이, 키, 몸무게, 급여, 부서 를 입력 받고 사원을 생성하여 배열에 저장
      String name = ScannerUtil.getString("이름 : ");
      System.out.println(name);
      int age = (int)ScannerUtil.getDouble("나이 : ");
      double height = ScannerUtil.getDouble("키 : ");
      double weight = ScannerUtil.getDouble("몸무계 : ");
      int salary = (int)ScannerUtil.getDouble("급여 : ");
      String dept = ScannerUtil.getString("부서 : ");
  
      Employee newEmp = new Employee(name, age, height, weight, salary, dept);
      empArr[n] = newEmp;

      // 배열의 값을 출력해보기
      System.out.println( Arrays.toString(empArr) );

      n++; // 방번호 증가

      // 방이 꽉차면 종료
      if(empArr.length <= n){
        System.out.println("사원을 등록할 공간이 부족합니다.이");
        System.exit(0);
      }
      
      // 계속 하시겠습니까?
      String res = ScannerUtil.getString("계속하시겠습니까?(y/n)");
  
      // y이면 계속 입력 받기 아니면 종료
      if(!"y".equalsIgnoreCase(res)){
        System.out.println(res + "를 입력 하셨습니다.\n 시스템을 종료 합니다.");
        System.exit(0);
      }
  
    }

  }
}
