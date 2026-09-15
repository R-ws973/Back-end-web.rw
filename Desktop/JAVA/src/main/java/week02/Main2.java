package week02;

public class Main2 { // 메인 클라스 시작

    public static void main(String[] args) { // 메인 메서드 시작

        System.out.println("경우의 수 : " + combination(24, 14)); // 24개 중 14개를 메서드인 combination()으로 계산한 경우의 수

        int totalcell = 25; // 총 칸 수
        int totalball = 15; // 총 공 수

        // 가운데 칸 공을 1개 고정값
        int remainingcell = totalcell - 1;
        int remainingball = totalball - 1;

        long answer = combination(remainingcell, remainingball); // 남은 칸에 남은 공을 배치하는 경우의 수

    }

    public static long combination(int n, int r) { // 조합 계산 메서드(함수)
        long numerator = 1; // 분자
        long denominator = 1; // 분모

        for (int i = 1; i <= r; i++){ // 분자와 분모를 계산하는 반복문, i는 1부터 r까지 증가
            numerator *= (n - i + 1); // 분자 계산
            denominator *= i; // 분모 계산
        }
        return numerator / denominator; // 조합 계산 결과 반환
    }

} // 메인 클래스 종료
