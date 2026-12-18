package com.kh.object1;

import com.kh.object1.practice.StaticSample;

public class App {
  public static void main(String[] args) {
    // static키워드가 붙어 있는 정적 멤버의 경우
    // 생성하지 않고 사용할 수 있다
    System.out.println(StaticSample.getValue());
  }
}
