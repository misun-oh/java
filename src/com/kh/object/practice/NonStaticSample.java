package com.kh.object.practice;

public class NonStaticSample {
  public void printLottoNumber(){
    // 명시적 형변환 
    // 실수->정수
    for(int i=0;i<=5;i++){
      int num = (int)Math.floor(Math.random() * 45 + 1);
      System.out.print(num + " ");
    }
  }

  public void outputChar(int num, char c){

  }

  public char alphabetter(){
    // return 0;
    return 'a';
  }

  public String mySubstring(String str, int index1, int index2){
    return "";
  }
}
