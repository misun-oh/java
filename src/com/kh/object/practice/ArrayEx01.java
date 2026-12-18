package com.kh.object.practice;

import java.util.Arrays;

public class ArrayEx01 {
  public static void main(String[] args) {
    // new int[방의 갯수]
    // int타입을 담을수 있는 공간 6개가 만들어 짐
    // 배열은 선언할때 []는 타입에 붙일수도 있고 변수명 붙일수도 있다

    // 중복된 이름으로 변수 선언 할 수 없다
    int[] lotto = new int[6];
    int lotto1[] = new int[6];

    // 반복문의 종류는 여러가지가 있어요!!
    for(int i=0;i<lotto.length;i++){
      //System.out.println("i : " + i);
      // 임의의 수를 추출하여 배열에 저장
      lotto[i] = (int)(Math.random()*45 + 1);
      System.out.print( lotto[i] + " " );
    }

    // 배열의 값을 출력
    System.out.println( Arrays.toString(lotto) ); // [값, 값, ...]
    // 기본 반복문
    for(int i=0;i<lotto.length;i++){
      System.out.print( lotto[i] + " " );
    }
    // 향상된 for문
    // lotto처럼 반복이 가능 요소의 경우, 요소를 하나씩 꺼내서 변수에 저장하고 반복문을 실행
    // 배열의 0번부터 끝방까지 순회
    for(int num : lotto){
      System.out.print( num + " ");
    }

    Arrays.stream(lotto).forEach(num ->{
      System.out.print( num + " ");

    });
  }
}
