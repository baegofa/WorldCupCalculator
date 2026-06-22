/**
 * Main 클래스
 * Step 1에서 만든 Team / Match 클래스가 잘 동작하는지 확인하는 테스트.
 *
 * (참고: 여기서는 경기 결과를 '직접' 손으로 팀에 반영한다.
 *  경기 결과를 자동으로 반영하는 로직은 Step 2에서 만든다.)
 */
public class Main {
    public static void main(String[] args) {
        // A조 4팀 생성 — (이름, FIFA 랭킹)
        // ※ FIFA 랭킹은 일단 임시 숫자. 나중에 실제 값으로 교체한다.
        Team mexico = new Team("멕시코", 13);
        Team rsa    = new Team("남아프리카공화국", 61);
        Team korea  = new Team("대한민국", 23);
        Team czech  = new Team("체코", 40);

        // 예시 경기 1: 멕시코 2 - 0 대한민국
        mexico.addWin();
        mexico.addGoals(2, 0);
        korea.addLoss();
        korea.addGoals(0, 2);

        // 예시 경기 2: 남아공 1 - 1 체코 (무승부)
        rsa.addDraw();
        rsa.addGoals(1, 1);
        czech.addDraw();
        czech.addGoals(1, 1);

        // 결과 출력
        System.out.println("===== A조 현재 성적 =====");
        System.out.printf("%-12s %3s %3s %3s %3s %5s %5s%n",
                "팀", "승", "무", "패", "승점", "득실", "페어");

        printTeam(mexico);
        printTeam(korea);
        printTeam(rsa);
        printTeam(czech);
    }

    /** 팀 한 줄을 보기 좋게 출력한다 */
    static void printTeam(Team t) {
        System.out.printf("%-12s %3d %3d %3d %4d %+5d %5d%n",
                t.getName(),
                t.getWon(), t.getDrawn(), t.getLost(),
                t.getPoints(), t.getGoalDifference(), t.getFairPlayScore());
    }
}
