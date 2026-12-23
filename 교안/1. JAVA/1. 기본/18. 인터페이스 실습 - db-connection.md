# DBConnection 인터페이스 UML 클래스 다이어그램

## 1. 클래스 다이어그램 (Mermaid)

VS Code(Markdown Preview Mermaid Support 확장 프로그램), GitHub, Notion 등에서 바로 미리보기로 확인할 수 있습니다.

```mermaid
classDiagram
    class DBConnection {
        <<interface>>
        +connect() void
        +executeQuery(String sql) void
        +disconnect() void
    }

    class Oracle {
        +connect() void
        +executeQuery(String sql) void
        +disconnect() void
    }

    class MySQL {
        +connect() void
        +executeQuery(String sql) void
        +disconnect() void
    }

    class MariaDB {
        +connect() void
        +executeQuery(String sql) void
        +disconnect() void
    }

    class Main {
        +main(String[] args)$ void
    }

    DBConnection <|.. Oracle : implements
    DBConnection <|.. MySQL : implements
    DBConnection <|.. MariaDB : implements
    Main ..> DBConnection : uses
```

---

## 2. 화살표 및 기호 설명

| 기호 | 관계 이름 | 자바 키워드 / 코드 특징 | 의미 |
| :--- | :--- | :--- | :--- |
| **`<<interface>>`** | 인터페이스 스테레오타입 | `interface` | 일반 클래스가 아닌 인터페이스임을 표시 |
| **`<|..`** (점선 + 빈 삼각형) | **실체화 (Realization)** | `implements` | `Oracle`, `MySQL`, `MariaDB`가 `DBConnection`의 추상 메서드를 구현 |
| **`..>`** (점선 + 일반 화살표) | **의존 (Dependency)** | 지역변수·매개변수 사용 | `Main`이 필드로 소유하지 않고 메서드 실행 중 일시적으로 사용 |
| **`+`** | Public 접근 제어자 | `public` | 외부에서 접근 가능한 공개 메서드 |
| **`$`** | Static 멤버 | `static` | 인스턴스 생성 없이 호출 가능한 정적 메서드 (`main`) |

---

## 3. 점선 vs 실선 요약

* **실선 (`───`)**: 멤버 변수(필드)로 직접 소유(`-->`, 연관)하거나 부모 클래스의 구현을 그대로 물려받는(`<|--`, 상속 `extends`) 강한 연결
* **점선 (`- - -`)**: 규칙(시그니처)만 맞추어 구현(`<|..`, 실체화 `implements`)하거나 메서드 안에서 잠깐 사용하는(`..>`, 의존) 느슨한 연결
