package com.kh;

public class Product {

  // 필드
  private String id;
  public String name;

  // 0보다 크고 200보다 작은 값
  // 필드에 직접 접근을 막고 get,set method를 이용해서 접근하도록 하는 것
  private int speed;

  public int getSpeed() {
    return speed;
  }

  public void setSpeed(int speed) {
    if(speed < 0 || speed > 200){
      System.out.println("speed는 0~200사이의 값만 입력 가능합니다. (입력값:%s)".formatted(speed) );
      return;
    }
    this.speed = speed;
  }


  
  // 생성자 - 기본 생성자
  // 생성자가 없으면 컴파일러에 의해 기본생성자가 만들어진다
  // public Product() {
  // }

  // 필드 초기화
  public Product(String id, String name) {
    System.out.println("매개변수가 있는 생성자가 호출 되었습니다.");

    this.id = id;
    this.name = name;
  }

  // 출력
  public void info(){
    System.out.println("%s %s".formatted(id, name));
  }
  
  // 반환
  public String infomation(){
    return "%s %s".formatted(id, name);
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  


}
