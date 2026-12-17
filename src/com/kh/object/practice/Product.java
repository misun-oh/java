package com.kh.object.practice;

// 클래스 선언부 - 코드블럭 밖에 코드를 작성하지 않는다!!!!!!
public class Product {
  // 필드 / 전역변수
  // 값을 초기화 하지 않으면 인스턴스가 만들어질때 타입의 기본값으로 세팅
  // 생성자에서 값을 세팅 할 수도 있다
  // new -> 생성자(필드 초기화) -> 인스턴스
  private String id;
  private String name;
  private String site;
  private int price;
  private double tax;
 
  public Product(String id, String name) {
    this.id = id;
    this.name = name;
  }

  // 기본 생성자
  public Product() {
  }

  // 이름은 같고 매개변수의 타입과 갯수가 다른 메서드 또는 생성자
  // 생성자의 오버로딩, 메서드의 오버로딩

  // 매개변수 있는 생성자
  public Product(String id, String name, String site, int price, double tax) {
    // 메서드 블럭 안에서는 지역변수가 우선된다
    // 필드에 접근 하려면 this키워드를 사용한다
    this.id = id;
    this.name = name;
    this.site = site;
    this.price = price;
    this.tax = tax;
  }
 
  public void info(){
    // 텍스트 블록을 이용해서 문자열을 출력하기
    // java 15++ 
    System.out.println(""" 
      id : %5$s
      name : %4$s
      site : %3$s
      price : %2$d
      tax : %1$.2f
       """.formatted(tax, price, site, name, id )
    
      );
  }
  
  public static void main(String[] args) {
    Product p = new Product();
    p.info();

    Product p1 = new Product("abc123", "아이폰17", "서울", 1500000, 150000);
    p1.info();

    new Product();
    new Product("", null, null, 0, 0);

  }

  public String information() {
    // 한줄 "" 
    // 여러줄 """"""
    return "%s %s %s %d %f".formatted(id, name, site, price, tax);
  }

  public int add(int i, int j) {
    return i+j;
  }

}
