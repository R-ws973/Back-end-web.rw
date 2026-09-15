package week01;
import java.util.Scanner;

public class LeapYearCheck01{ // 윤년 확인 프로그램
    public static void main(String[] args) { // 메인 메서드 시작
        Scanner scanner = new Scanner(System.in); // 스캐너 객체 생성
        System.out.print("연도를 입력하세요: "); // 사용자에게 연도 입력 요청
        int year = scanner.nextInt(); // 사용자 입력을 정수로 읽음

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) { // 윤년 조건 확인
            System.out.println(year + "년은 윤년입니다."); // 윤년일 경우 출력
        } else {
            System.out.println(year + "년은 윤년이 아닙니다."); // 윤년이 아닐 경우 출력
        }
        scanner.close(); // 스캐너 객체 닫기
    } // 메인 메서드 끝
}