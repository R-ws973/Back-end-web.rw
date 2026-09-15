package week01;
import java.util.Scanner; // 사용자 입력을 받기 위한 import

public class Baseballgame {

    int numArr[] = new int[3]; // 3자리 숫자를 저장할 배열(난수 생성)
    int input[] = new int[3]; // 사용자 입력을 저장할 배열(사용자 입력)

    public void rand() { // 난수 생성 메서드
        for (int i = 0; i < numArr.length; i++) {
            numArr[i] = (int) (Math.random() * 10); // 1 ~ 9까지 난수 생성
        }

        if (numArr[0] == numArr[1] || numArr[0] == numArr[2] || numArr[1] == numArr[2]) { //세 자리 중에 두 자리가 같을 때
            rand(); //메서드 다시 실행
        }
    }

public void input(){ // 사용자 입력을 받는 메서드
    Scanner sc = new Scanner(System.in); // 사용자 입력을 받기 위한 Scanner 객체 생성

    int strike = 0; // 스트라이크 개수를 저장하는 변수
    int ball = 0; // 볼 개수를 저장하는 변수

    int[] inputArr = new int[3]; // 사용자 입력을 저장할 배열(임시)

    rand(); // 난수 생성 메서드 호출
    while (true){ // 사용자 입력을 반복적으로 받기 위한 무한 루프
        System.out.println("세 자리 숫자를 입력하세요: "); // 사용자에게 입력을 요청하는 메시지
        for (int i = 0; i < inputArr.length; i++){ // 사용자에게 세 자리 숫자를 입력받기 위한 반복문 시작
            inputArr[i] = sc.nextInt(); // 사용자 입력을 배열에 저장
            for (int j = 0; j < i; j++) // 이전에 입력한 숫자와 중복되는지 확인
                if (inputArr[i] == inputArr[j]){ // 중복된 숫자가 입력되었을 때
                    System.out.println("중복된 숫자는 입력할 수 없습니다. 다시 입력하세요.");
                    i--; // 중복된 숫자를 다시 입력하도록 인덱스를 감소
                    break; // 중복 확인 루프 종료
                }
        }

            strike = 0; // 스트라이크 개수를 초기화
    ball = 0; // 볼 개수를 초기화

    for (int i =0; i < inputArr.length; i++){ // 사용자 입력 배열을 순회
        for (int j = 0; j < numArr.length; j++){ // 난수 배열을 순회
            if (inputArr[i] == numArr[j]) { // 숫자가 일치할 때
                if ( i == j) { // 인덱스가 일치하면 스트라이크
                    strike++; // 스트라이크 개수 증가
                } else { // 인덱스가 일치하지 않으면 볼
                    ball++; // 볼 개수 증가
                }
            }
        }
    }

    if (strike == 0 && ball == 0) { // 스트라이크와 볼이 모두 없을 때(아웃)
        System.out.println("아웃"); // 아웃 메시지 출력
        } else {
            System.out.println(strike + " 스트라이크 " + ball + " 볼"); // 스트라이크와 볼 개수 출력
        }

        if (strike != 3) { // 3 스트라이크가 아닐 때
            continue; // 3 스트라이크가 아닐 때 다음 입력으로 계속 진행
        } else { // 3 스트라이크일 때 게임 종료
            System.out.println("축하합니다! 3 스트라이크로 게임에서 승리했습니다."); // 3 스트라이크일 때 승리 메시지 출력
            break; // 게임 종료
        }
    } // input 메서드 종료

    }


    public static void main(String[] args) { // 프로그램 시작 지점
        Baseballgame game = new Baseballgame(); // Baseballgame 객체 생성
        game.input(); // 사용자 입력 메서드 호출
    } // main 메서드 종료

} // Baseballgame 클래스 종료