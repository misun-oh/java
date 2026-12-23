package com.kh.interface1;

import com.kh.inherit.practice.Person;

public class App {
  public static void main(String[] args) {
    // 인터페이스는 타입으로 사용할 수 있다
    // 인터페이스의 구현체 -> 인터페이스로 자동 형변환 (다형성)
    Printable p = new Person(10, 150, 55);
    p.printInfo();
    
  }
}
