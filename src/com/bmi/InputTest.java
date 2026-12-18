package com.bmi;

import java.util.Scanner;

public class InputTest {
  public static void main(String[] args) {
    // 입력받기
    // java의 표준입출력을 통해 콘솔창으로부터 사용자의 입력값을 전달 받아옴
    Scanner scan = new Scanner(System.in);

    System.out.println("이름을 입력하세요");
    // 콘솔창으로부터 사용자의 입력을 대기하다가 엔터를 누르면 입력 값을 받아는 역할
    // 사용자의 입력값에 공백 있는경우 공백으로 끊어서 읽어온다
    String name = scan.next();
    System.out.println(name + "님 환영합니다.");
    // 한줄을 몽땅 받아서 문자열로 반환
    String line = scan.nextLine();
    String line1 = scan.nextLine();
    System.out.println("사용자 입력값 : "+line);
    System.out.println("사용자 입력값 : "+line1);


    // 콘솔창으로 부터 사용자의 키와 몸무계를 입력 받아서 bmi를 출력하는 프로그램
  }
}
