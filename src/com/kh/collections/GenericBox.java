package com.kh.collections;

// 클래스를 정의시 <T> 제네릭 문법을 이용하여 외부로 부터 타입을 받아 올수 있도록 한다
// T : 타입이 들어가는 변수이름
public class GenericBox <T>{
  private T content;

  public T getContent() {
    return content;
  }

  public void setContent(T content) {
    this.content = content;
  }
  
}
