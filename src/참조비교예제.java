public class 참조비교예제 {
    public static void main(String[] args) {
        int a = 10;
        int b = 10;
        System.out.println(a == b); // true (값 10과 10이 같음)

        String s1 = new String("hello");
        String s2 = new String("hello");
        System.out.println(s1 == s2); // false! 내용은 같지만 서로 다른 객체(다른 주소)
        
        // 문자열의 비교는 메서드를 이용한다!!!! 
        // equals메서드 : object의 메서드로 스택영역의 값을 비교하는 역할
        // String객체는 equals메서드를 재정의 => 문자열의 값을 비교 
        System.out.println("equals메서드 비교 : " + s1.equals(s2));

        
        String s3 = "hello";
        String s4 = "hello";
        System.out.println(s3 == s4); // true! 문자열 리터럴은 자바가 같은 객체를 재사용함
    }
}