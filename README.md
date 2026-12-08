# Java Swing 실습 과제

Java Swing으로 화면 구성, 키보드·마우스 이벤트 처리, 입력 검증을 실습한 과제 4개입니다. 각 폴더에 Java 소스와 Java 8 호환 실행용 클래스 파일이 있습니다.

| 과제 | 기능 | 실행 클래스 |
| --- | --- | --- |
| [4×4 색상 바둑판](01-color-grid/) | 칸을 클릭하면 선택한 색을 표시하고, 마우스를 올리면 색상 이름과 행·열을 보여줍니다. | `Plate4x4Frame` |
| [블록 생성·드래그](02-block-dragging/) | `M` 키로 블록을 만들고, 마우스로 블록을 끌어 배치합니다. | `BlockCreationAndDraggingFrame` |
| [방향키 바둑판](03-keyboard-board/) | 방향키로 블록을 움직이고, 스페이스바로 중앙에 복귀하며, 블록을 클릭해 색을 바꿉니다. | `BlockMovingByKeyFrame` |
| [동전 교환기](04-money-changer/) | 금액을 큰 권종부터 분할합니다. 잘못된 입력을 처리하고, 배경을 더블클릭하면 색이 바뀝니다. | `MoneyChangerFrame` |

## 실행 방법

그래픽 창을 띄울 수 있는 환경에서 JDK 8 이상을 사용합니다. 각 과제 폴더에서 표에 적힌 클래스를 실행하세요. 동전 교환기 예시는 다음과 같습니다.

```sh
cd 04-money-changer
java -cp . MoneyChangerFrame
```

소스를 수정했다면 같은 폴더에서 다시 컴파일한 뒤 실행하세요.

```sh
javac -encoding UTF-8 MoneyChangerFrame.java
java -cp . MoneyChangerFrame
```
