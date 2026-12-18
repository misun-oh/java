package com.kh.object;

import com.kh.object.practice.NonStaticSample;

public class AppNonStaticSample {
  public static void main(String[] args) {
    /* 
    인스턴스 멤버(필드+메서드)
      new 키워드에 의해서 메모리에 올라가면 변수이름으로 접근해서 사용

    정적 멤버(필드+메서드)
      static키워드가 붙어 있으면 프로그램 실행과 동시에 메모리에 올라가서 클래스이름으로 접근해서 사용
      
    */ 
  
   
    // 인스턴스 멤버 호출
    NonStaticSample nss = new NonStaticSample();
    nss.printLottoNumber();
   
    // 정적 멤버 호출
    // 정적(static) 메서드는 클래스명으로 접근 한다
    NonStaticSample.printLottoNumber();
  }
}
