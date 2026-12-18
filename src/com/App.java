package com;

import com.kh.Product;

// 패키지(폴더구조)가 다른경우 클래스의 위치를 알려줘야함!!!


// 클래스 선언부
public class App {

  // 실행 메서드
  public static void main(String[] args) {
    // 상품 3개를 만들기
    // 타입 변수명 = new + 생성자 = 인스턴스
    Product p1 = new Product("id1234", "아이폰17");

    // 메서드 내부에서 출력
    p1.info();

    // 문자열을 반환 -> 호출한곳에서 메서드를 이용해서 출력
    System.out.println(p1.infomation());

    String name = p1.name;
    System.out.println("============" + name);
    p1.name = "갤럭시 23";
    System.out.println(p1.infomation());

    int speed =  p1.getSpeed(); // 타입의 기본값 0
    System.out.println("1. speed = " + speed);
    p1.setSpeed(100); // 100
    System.out.println("2. speed = " + p1.getSpeed());

    // 메서드를 호출하고 상품의 정보를 출력

    // 상품의 가격을 변경해보기

    // 부가세 변경하기

  }
  // 필드

  // 생성자
  // 1. 반타 없음 2. 클래스명과 같은이름

  // 메서드 ( 접제 반타 이름(매변타 매변이){} )
}
