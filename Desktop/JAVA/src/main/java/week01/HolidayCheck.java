package week01; // 주어진 패키지명
import java.util.Scanner; // 사용자 입력을 받기 위한 import
import com.ibm.icu.util.Calendar; // 양력 달력을 사용하기 위한 import
import com.ibm.icu.util.ChineseCalendar; // 음력 달력을 사용하기 위한 import

public class HolidayCheck {
    public static void main(String[] args) { // 메인 메서드 시작

        Scanner scanner = new Scanner(System.in); // Scanner 객체 생성

        System.out.print("확인할 날짜를 입력하세요 (yyyy-mm-dd): "); // 사용자에게 입력 안내 메시지 출력
        String dt = scanner.nextLine(); // 사용자로부터 입력받은 날짜 문자열 저장

        scanner.close(); // Scanner 객체 닫기
        
        try {
            if (isLunar(dt)) {
                System.out.println("입력한 날짜는 음력 명절입니다.");
            } else {
                System.out.println("입력한 날짜는 음력 명절이 아닙니다.");
            }
        } catch (Exception e) {
            System.out.println("날짜 형식이 올바르지 않습니다.");
        }

    } // main 메서드 종료
    private static boolean isLunar(String dt) throws Exception { // 주어진 양력날짜가 음력인지 확인하는 메서드
        boolean result = false; // 결과를 저장할 변수

        String[] arrLunar ={
            "01-01" // 설날2
            , "01-02" // 설날3
            , "04-08" // 석가탄신일
            , "08-15" // 추석
            , "09-09" // 중양절
            , "12-30" // 섣달 그믐날
        };

        
        ChineseCalendar chinaCal = new ChineseCalendar(); // 음력 달력 객체 생성
        Calendar cal = Calendar.getInstance(); // 양력 달력 객체 생성
        cal.set(Calendar.YEAR, Integer.parseInt(dt.substring(0, 4))); // 양력 날짜의 연 설정
        cal.set(Calendar.MONTH, Integer.parseInt(dt.substring(5, 7)) - 1); // 양력 날짜의 월 설정
        cal.set(Calendar.DAY_OF_MONTH, Integer.parseInt(dt.substring(8, 10))); // 양력 날짜의 일 설정
        chinaCal.setTimeInMillis(cal.getTimeInMillis()); // 양력 날짜를 기준으로 음력 달력 설정

        int chinaMM = chinaCal.get(ChineseCalendar.MONTH) + 1; // 음력 월 계산
        int chinaDD = chinaCal.get(ChineseCalendar.DAY_OF_MONTH); // 음력 일 계산

        String chinaDate = "" ; // 음력 날짜 문자열 초기화
        if(chinaMM < 10) // 음력 월이 10 미만인 경우
            chinaDate += "0" + Integer.toString(chinaMM); // 음력 월 문자열 추가
        else // 음력 월이 10 이상인 경우
            chinaDate += Integer.toString(chinaMM); // 음력 월 문자열 추가

        chinaDate += "-"; // 구분자 추가

        if(chinaDD < 10) // 음력 일이 10 미만인 경우
            chinaDate += "0" + Integer.toString(chinaDD); // 음력 일이 10 미만인 경우
        else // 음력 일이 10 이상인 경우
            chinaDate += Integer.toString(chinaDD); // 음력 일 문자열 추가

        for(int i = 0; i < arrLunar.length; i++) { // 배열을 순회하며 음력 날짜와 비교
            String tmpLinar = arrLunar[i]; // 배열에서 음력 날짜를 가져옴
            if(chinaDate.equals(tmpLinar)) { // 음력 날짜가 배열의 날짜와 일치하는지 확인
                result = true; // 일치하면 결과를 true로 설정
                break; // 반복문 종료
            }
        


        }
        return result; // 결과 반환
    }
}
