package com.kh.object2.practice;

// 한권의 책을 만들어내는 틀
public class Book extends Object {
  // 필드
  private String title;
  private int price;
  private double discountRate;
  private String author;
  private int discountPrice;
  
  public int getDiscountPrice() {
    // 정수 + 정수 = 정수
    // 정수 + 실수 = 실수 (연산이 가능한 타입으로 형 변환 후 연산이 됨)
    // 정수 + (int)실수 = 정수
    // (int)(정수 + 실수) = 정수
    // (int)정수 + 실수 = 실수
    // 실수 + 실수 = 실수
    return (int)(price - price * discountRate);
  }

  // 생성자
  public Book() {
  }
  
  public Book(String title, int price, double discountRate, String author) {
    this.title = title;
    this.price = price;
    this.discountRate = discountRate;
    this.author = author;
  }

  // 메서드 - 필드의 값을 문자열로 만들어서 반환
  public String information(){
    // 메서드에서 필드에 접근
    // 필드(= 전역변수)는 클래스 내부에서 어디서든 사용할 수 있다
    // -> 로컬변수가 같은 이름을 사용하고 있을때는 this키워드를 붙여야 한다!!!
    return "%s \t %d \t %f \t %s".formatted(title, price, discountRate, this.author);
    //return "";

  }

  // Override : 부모가 가진 메서드를 재정의
  // @ : 어노테이션
  // 부모 메서드를 재정의 하는것이 맞는지 확인 후 다르면 컴파일 오류를 발생 시킴
  // 부모메서드의 선언부와 똑같은지 확인
  @Override
  public String toString() {
    // 도서의 이름과 할인된 가격을 출력
    return "%s \t %,d원".formatted(title, getDiscountPrice());
  }

  @Override
  public boolean equals(Object obj) {
    // 자식타입으로 형변환 하기 위해 타입을 확인 한다
    if(obj instanceof Book){
      Book b = (Book)obj;
      if(title.equals(b.title) ){
        return true;
      }
    }
    return false;
  }
  

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public int getprice() {
    return price;
  }

  public void setprice(int price) {
    this.price = price;
  }

  public double getDiscountRate() {
    return discountRate;
  }

  public void setDiscountRate(double dR) {
    discountRate = dR;
  }

  public String getAuthor() {
    return author;
  }

  public void setAuthor(String author) {
    this.author = author;
  }
}
