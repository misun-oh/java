package com;

public class 사람 {
    private String 이름;

    // 생성자를 1개라도 만드는경우 기본생성자를 만들어 주지 않는다
    // 기본생성자가 없음
    public 사람(String 이름) {
        this.이름 = 이름;
    }

    // 기본생성자
    public 사람(){}
    
    public String get이름() {
        return 이름;
    }

    public void 소개하기() {
        System.out.println("저는 " + 이름 + "입니다.");
    }
}
