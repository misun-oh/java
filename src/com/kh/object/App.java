package com.kh.object;

import com.kh.object.practice.Product;

public class App {
  public static void main(String[] args) {
    // 여러개의 상품 만들어서 출력하기
    Product p1 =  new Product("ssgnote9", "갤럭시 노트9", "경기도 수원", 96000, 10.0);
    Product p2 = new Product("lgxnote5", "LG스마트폰5", "경기도 평택", 78000, 0.7);
    Product p3 = new Product("ktsnote3", "KT스마트폰3", "서울시 강남", 250000, 0.3);

    p1.info();
    p2.info();
    p3.info();

    // information : 문자열을 만들어서 반환 하는 함수
    String msg = p1.information();
    System.out.println(msg);

    // 2줄을 한줄로
    System.out.println( p1.information() );


    int i = p1.add(1,2);
    

  }
}
