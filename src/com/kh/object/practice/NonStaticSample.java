package com.kh.object.practice;

import java.util.Arrays;

public class NonStaticSample {

  public static void printLottoNumber(){

    int[] lotto = new int[6];
    // 임의의 수 6개를 중복없이 출력
    for(int i=0;i<=5;i++){
      int num = (int)Math.floor(Math.random() * 45 + 1);
      System.out.print(num + " ");
      lotto[i] = num;

      // 중복된 경우 해당 방에 값을 다시 추출
      // 앞에 있는 방들의 값을 모두 확인
      for(int j=0;j<i;j++){
        if(num == lotto[j]){
          System.out.println("중복 발생!!!" + num + "은 중복 되었어요");
          i--;
        }
      }
    }

    System.out.println( Arrays.toString(lotto));
  }

  public static void printLottoNumber_반복연습(){
    // 명시적 형변환 
    // 실수->정수

    // 배열의 단점을 극복 -> 리스트
    // 방의 갯수가 고정되어 있음
    // 데이터의 타입이 고정
    int[] lotto = new int[6];
    lotto[0] = 1;
    // 값을 주어서 초기화
    int[] lotto1 = {1,2,3,4,5,6};
    System.out.println("");

    // 타입의 기본값으로 초기화됨
    String[] strArr = new String[6];
    String[] strArr1 = {"봄", "여름", "가을", "겨울"};
    System.out.println("strArr1의 방의 갯수" + strArr1.length);

    // TODO : 출력 안됨 확인
    System.out.println( Arrays.toString(strArr1) );
    

    // 임의의 수 6개를 중복없이 출력
    for(int i=0;i<=5;i++){
      int num = (int)Math.floor(Math.random() * 45 + 1);
      System.out.print(num + " ");
      lotto[i] = num;

      // 중복된 경우 해당 방에 값을 다시 추출
      // 앞에 있는 방들의 값을 모두 확인
      for(int j=0;j<i;j++){
        if(num == lotto[j]){
          System.out.println("중복 발생!!!" + num + "은 중복 되었어요");
          i--;
        }
      }
    }

    System.out.println( Arrays.toString(lotto));
  }

  public void outputChar(int num, char c){
    // num만큼 반복해서 c를 출력하세요
    for(int i=0;i<num;i++){
      System.out.print(c);
    }

  }

  public char alphabetter(){
    // 영문자를 반환 하세요

    int num = (int)(Math.random() * 26) + 'a';
    char c = (char)num;
    
    return c;
  }

  public String mySubstring(String str, int index1, int index2){
    // 시작은 포함 끝은 포함하지 않는다
    return str.substring(index1, index2);
  }

  public static void main(String[] args) {
    NonStaticSample nss = new NonStaticSample();
    // char타입 : 하나의 문자를 저장할수 있는 공간
    // ''로 감싼다 -> 아무것도 입력하지 않으면 오류
    //char c = '';
    char c = 'a';
    // a를 10번 반복해서 출력
    nss.outputChar(10, 'a');
    

    System.out.println("\n====================");

    System.out.println( nss.alphabetter() );

    System.out.println("====================");

    System.out.println( nss.mySubstring("hello", 2, 4));


    // nss.printLottoNumber();

    // 정적멤버에서는 정적멤버만 사용이 가능하다!
    // static키워드가 붙어있는 멤버는 생성하지 않고 바로 호출 할 수 있다
    printLottoNumber();
  }
}
