package worldCalc;

import java.util.List;

/**
 * Main 클래스 — 2장 데모
 * A조 6경기를 모두 넣고, 동점자 규칙이 적용된 순위표를 출력한다.
 */
public class Main {
    public static void main(String[] args) {
        Group groupA = new Group("A");
        Team mexico = new Team("멕시코", 13);
        Team rsa    = new Team("남아공", 61);
        Team korea  = new Team("대한민국", 23);
        Team czech  = new Team("체코", 40);
        groupA.addTeam(mexico);
        groupA.addTeam(rsa);
        groupA.addTeam(korea);
        groupA.addTeam(czech);

        // A조 6경기 (라운드 로빈: 4팀이면 6경기)
        addMatch(groupA, mexico, korea, 2, 1);   // 멕시코 승
        addMatch(groupA, mexico, czech, 0, 1);   // 체코 승
        addMatch(groupA, mexico, rsa,   3, 0);   // 멕시코 승
        addMatch(groupA, korea,  rsa,   2, 0);   // 대한민국 승
        addMatch(groupA, korea,  czech, 1, 0);   // 대한민국 승
        addMatch(groupA, rsa,    czech, 1, 1);   // 무승부

        // === 순위표 출력 ===
        System.out.println("===== A조 순위표 =====");
        System.out.printf("%-4s %-8s %2s %2s %2s %2s %3s %4s %3s%n",
            "순위", "팀", "경", "승", "무", "패", "승점", "득실", "득점");

        List<TeamRecord> standings = groupA.getStandings();
        int rank = 1;
        for (TeamRecord r : standings) {
            System.out.printf("%-4d %-8s %2d %2d %2d %2d %3d %+4d %3d%n",
                rank++, r.getTeam().getName(),
                r.getPlayed(), r.getWon(), r.getDrawn(), r.getLost(),
                r.getPoints(), r.getGoalDifference(), r.getGoalsFor());
        }

        System.out.println("\n※ 멕시코·대한민국은 승점 6 동률 → 상대전적(멕시코 2-1 승)으로 멕시코 1위");
    }

    /** 경기 하나를 만들어 조에 넣는 도우미 메서드 */
    static void addMatch(Group g, Team home, Team away, int hg, int ag) {
        Match m = new Match(home, away);
        m.setResult(hg, ag);
        g.addMatch(m);
    }
}
