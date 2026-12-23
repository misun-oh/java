package com.kh.interface2;

public class Oracle implements DBConnection{

  private final String NAME = "Oracle";

  @Override
  public void connect() {
    System.out.println( NAME + " DB에 접근합니다.");
  }

  @Override
  public void executeQuery(String sql) {
    System.out.println( NAME + " DB에서 %s 문장을 실행 합니다.".formatted(sql));
  }

  @Override
  public void disconnect() {
    System.out.println( NAME + " DB에 연결을 끊습니다.");
  }

}
