public class App {

    // 메서드로 만들기
    public void print(){
/*
        이름: 홍길동
        나이: 20
        키: 175.5
        재학 여부: true
        */
        String name = "홍길동";
        int age = 20;
        double height = 175.5;
        boolean absenceYn = true;

        System.out.println("이름 : " + name);
        System.out.printf("나이 : %06d\n", age);

        System.out.printf("키 : %.2f\n", height);
        System.out.println("재학여부" + absenceYn);

        String msg = """
            이름 : %s
            나이 : %d
        """.formatted(name, age);
        System.out.println(msg);
    }

    public static void main(String[] args) throws Exception {
        
        App app =  new App();
        app.print();
        
        System.out.println("Hello, World!");
    }
}
