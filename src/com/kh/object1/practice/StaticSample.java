package com.kh.object1.practice;

public class StaticSample {
  // 필드
  private static String value;

  // 생성자
  public StaticSample(String value) {
    this.value = value;
  }

  public StaticSample() {
  }

  // getter/setter
  // 필드의 값을 반환
  public static String getValue() {
    // 정적메서드는 정적 멤버(필드, 메서드)만 사용이 가능하다
    return value;
  }

  // 필드의 값을 변경
  public static void setValue(String value) {
    StaticSample.value = value;
  }
  
  // 메서드
  public static void toUpper(){
    // value 값을 모두 대문자로 변경
    value.toLowerCase();// 모두 소문자로 변경
    value = value.toUpperCase();// 모두 대문자로 변경
  }

  public static void setChar(int index, char c){
    // value가 가지고 있는 index번째 문자를 c로 변경
    // String.charAt(), String.replace()
    // 1. 해당위치의 문자 찾기
    char c1 = value.charAt(index);
    // 2. 문자 변경하기
    // replace는 변경한 값을 반환 하는 함수이므로 반환된값을 다시 변수에 저장
    value = value.replace(c1, c);

  }

  public static int valueLength(){

    return value.length();
  }

  public static String valueConcat(String str){
    //return "";
    // return value + str;
    return value.concat(str);
  }
  
  public static void main(String[] args) {
    // String.charAt()
    // String.replace()

    // 문자열에서 해당 위치(인덱스)에 있는 문자를 반환
    char c = "hello".charAt(1);
    System.out.println(c);
    String str = "hello".replace('e', 'o');
    System.out.println(str);
    value="hello";
    setChar(2, 'o');
    

  }
}
