package com.kh.object.practice;

public class CharEx01 {
  
  public static void main(String[] args) {
    char a = 65;
    //System.out.println(a);
    char A = 'A';
    //System.out.println(A);

    // 임의의 알파벳 하나를 추출 하시오
    // 영문자의 범위에 해당하는 임의의 수를 추출
    // 65 ~ 90 : 26자
    //int num = (int)(Math.random() * 26) + 97;
    int num = (int)(Math.random() * 26) + 'a';
    char c = (char)num;
    System.out.println(c);
  }
}
