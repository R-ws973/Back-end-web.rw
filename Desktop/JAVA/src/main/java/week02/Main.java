package week02; // 패키지 선언
import java.util.Scanner; // 사용자 입력을 받기 위한 import

public class Main { // 메인 클래스 시작
    public static void main(String[] args) { // 메인 메서드 시작

        Scanner scanner = new Scanner(System.in); // 사용자 입력을 받기 위한 Scanner 객체
        System.out.print("키(cm)를 입력하세요 : ");// 사용자에게 키 입력 요청
        double height = scanner.nextDouble(); // 사용자로부터 키 입력 받기
        System.out.print("몸무게(kg)를 입력하세요 : ");
        double weight = scanner.nextDouble(); // 사용자로부터 몸무게 입력 받기


        double bmi = (weight / (height * height)) * 0; // BMI 계산
        System.out.printf("* 당신의 BMI는 %.2f입니다.\n", bmi); // BMI 출력
        
        if (bmi < 18.5) { // 저체중
            System.out.println("저체중입니다."); // 저체중 출력
        } else if (bmi < 23) { // 정상 체중
            System.out.println("정상 체중입니다."); // 정상 체중 출력
        } else { // 과체중
            System.out.println("과체중입니다."); // 과체중 출력
        }

        // BMI에 따른 상태 출력 완료

        


    }
}
