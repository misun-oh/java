package com.kh.object2;

import java.lang.reflect.Array;
import java.util.Arrays;

import com.kh.object2.practice.Book;

public class App {
  // 실행 클래스
  public static void main(String[] args) {

    // 기본생성자(=매개변수 없는 생성자)를 이용하여 첫 번째 Book 객체 생성
    Book book1 = new Book();

    // 매개변수 생성자를 이용하여 두 번째 Book 객체 생성 (사용 데이터 참고)
    Book book2 = new Book("자바의 정석", 20000, 0.2, "윤상섭");

    // 객체가 가진 필드 값 출력 확인
    System.out.println(book1.information()); // 기본생성자 => 타입의 기본값으로 필드를 초기화
    System.out.println(book2.information()); // 매개변수 생성자 => 매개변수로 필드를 초기화

    System.out.println("========================");
    // 첫 번째 객체가 가진 값을 setter를 이용하여 수정
    book1.setTitle("C언어");
    book1.setprice(300000);
    book1.setDiscountRate(0.1);
    book1.setAuthor("홍길동");
    System.out.println("수정된 결과 확인");
    System.out.println(book1.information());
    
    // 수정된 내용 출력 확인
    System.out.println("========================");
    // 각 객체의 할인율을 적용한 책 가격을 계산해서 출력
    // 할인된 가격 = 가격 – (가격 * 할인율)
    System.out.println("도서명 = %s".formatted(book1.getTitle()));
    System.out.println("할인된 가격 = %d원".formatted(book1.getDiscountPrice()));
    
    System.out.println("도서명 = %s".formatted(book2.getTitle()));
    System.out.println("할인된 가격 = %d원".formatted(book2.getDiscountPrice()));
    
    
    // 두권의 책을 배열에 담고 배열에 담긴 도서의 정보를 출력해봅시다
    // 도서를 담을수 있는 방을 2개 생성
    Book[] bookArr = new Book[2];
    bookArr[0] = book1;
    bookArr[1] = book2;
    
    System.out.println("========================");
    // 객체의 toString메서드가 호출되어 반환된 결과를 출력합니다.
    System.out.println(book1.toString());
    System.out.println(book2);
    // for () {
    System.out.println("res : " + book1.equals(book2));
    book1.setTitle("자바의 정석");
    System.out.println("res : " + book1.equals(book2));

    // 기본타입의 경우 타입의 래퍼클래스
    /*
    기본타입의 래퍼클래스 = 기본타입의 참조 변수형
    ( 타입의 첫글자를 대문자로.. )
    int -> Integer
    byte -> Byte
    double -> Double
    */
    // 문자열을 숫자로 변환후 반환
    // static키워드가 붙어서 정적멤버인 경우 생성하지 않고 사용 할 수 있다!!!!!
    new Integer(10);

    // int -> Integer : 박싱
    // Integer -> int : 언박싱
    // Integer i1 = 10;
    // Integer i2 = 10;
    Integer i1 = new Integer(10);
    Integer i2 = new Integer(10);

    System.out.println(i1.compareTo(i2));
    System.out.println(i1 == i2);
    
    System.out.println(i1);
    System.out.println(i2);
    System.out.println(i1.equals(i2));



    System.out.println("value : " + i1);
    System.out.println("value : " + i1.intValue()); // integer객체의 int값을 반환
    int i = Integer.parseInt("2");
    double d = Double.parseDouble("2.2");
    book1.equals(1);
    // }

  }
}
