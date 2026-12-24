package com.kh.collections;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentFileToMap {

    // 학생 정보를 담을 클래스 (Java 16+ record 사용, 일반 class로 변경 가능)
    public record Student(String id, String name, int score) {}

    public static void main(String[] args) {
        
        Path filePath = Path.of("src","목록.txt");

        try {
            // 1. 학생목록.txt 파일 생성 (테스트용 샘플 데이터 쓰기)
            String sampleData = """
                    S01,김철수, 90
                    S02,이영희,95
                    S03,박민수,88
                    """;
            // 문자열을 파일로 출력! (어디에 무엇을 문자코드)
            Files.writeString(filePath, sampleData, StandardCharsets.UTF_8);

            ///////////////////////////////////////////////////////////////
            

            // 2. 파일을 읽어서 Student 리스트 만들기
            List<Student> studentList = StudentFileToMap.readStudentsFromFile(filePath);
            

            //////////////////////////////////////////////////////////////
            // 3. Map을 만들고 타이틀("학생목록")과 학생목록 리스트 담기
            Map<String, List<Student>> dataMap = new HashMap<>();
            dataMap.put("학생목록", studentList);

            // 4. Map에서 꺼내어 결과 확인
            List<Student> loadedList = dataMap.get("학생목록");
            System.out.println("=== " + "학생목록 (" + loadedList.size() + "명) ===");
            for (Student s : loadedList) {
                System.out.println(s.id() + " | " + s.name() + " | " + s.score() + "점");
            }

        } catch (IOException e) {
            System.err.println("파일 처리 중 오류 발생: " + e.getMessage());
        }
    }

    /**
     * 파일에서 한 줄씩 읽어 List<Student>로 반환하는 메서드
     * 
     * 메서드 선언부에 throws라는 키워드가 붙은경우, 해당 메서드가 예외를 발생시킬 소지가 있다는 의미
     * 해당 메서드를 호출 하는곳에서 예외 처리를 해야한다
     * -> 호출하는곳으로 예외의 대한 처리를 위임
     * @throws IOException 
     */
    public static List<Student> readStudentsFromFile(Path path) throws IOException {
        List<Student> list = new ArrayList<>();
        // throws 예외 : 메서드 실행중 예외가 발생할 소지가 있다
        // -> 오류에 대한 처리
        // -> try~catch, throws
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        for(String str : lines){
            System.out.println(str);
        }
        System.out.println("list.size() : " + lines.size());


        for (String line : lines) {
            System.out.println("line : " + line);
            // 문자열을 구분자로 끊어서 배열로 반환
            // 배열[0]
            /*
            String[] arr = line.split(",");
            System.out.println("arr" + arr);
            System.out.println(Arrays.toString(arr)); // []안에 요소의 값을 출력
            Student s = new Student(arr[0], arr[1], Integer.parseInt(arr[2].trim()));
            */
           
            // line.isEmpty() 
            // line.isBlank() : "   "
            if (line.isBlank()) continue; // 빈 줄 무시

            String[] parts = line.split(",");
            // 배열에 방이 없으면 오류 발생
            if (parts.length == 3) {
                String id = parts[0].trim();
                String name = parts[1].trim();
                int score = Integer.parseInt(parts[2].trim());

                list.add(new Student(id, name, score));
            }
        }
        return list;
    }
}