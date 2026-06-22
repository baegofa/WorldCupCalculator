/**
 * Main 클래스
 * 새 구조가 잘 도는지, 특히 '상대 전적'이 되는지 확인한다.
 */
public class Main {
    public static void main(String[] args) {
        // 1) A조와 팀 만들기 (이름, FIFA랭킹은 임시값)
        Group groupA = new Group("A");
        Team mexico = new Team("멕시코", 13);
        Team rsa    = new Team("남아프리카공화국", 61);
        Team korea  = new Team("대한민국", 23);
        Team czech  = new Team("체코", 40);
        groupA.addTeam(mexico);
        groupA.addTeam(rsa);
        groupA.addTeam(korea);
        groupA.addTeam(czech);

        // 2) 경기 결과를 'Match 객체'로 만들어 조에 저장한다
        Match m1 = new Match(mexico, korea);   // 멕시코 2-0 대한민국
        m1.setResult(2, 0);
        m1.setCards(1, 0, 2, 0);               // 멕시코 경고1 / 한국 경고2
        groupA.addMatch(m1);

        Match m2 = new Match(rsa, czech);      // 남아공 1-1 체코
        m2.setResult(1, 1);
        groupA.addMatch(m2);

        Match m3 = new Match(korea, czech);    // 대한민국 3-1 체코
        m3.setResult(3, 1);
        groupA.addMatch(m3);

        // 3) 조별리그 전체 성적
        System.out.println("===== A조 전체 성적 =====");
        for (Team t : groupA.getTeams()) {
            TeamRecord r = groupA.fullRecord(t);
            System.out.printf("%-12s %d승 %d무 %d패 / 승점 %d / 득실 %+d / 페어 %d%n",
                t.getName(), r.getWon(), r.getDrawn(), r.getLost(),
                r.getPoints(), r.getGoalDifference(), r.getFairPlayScore());
        }

        // 4) 상대 전적 — 새 구조의 핵심 증명
        System.out.println("\n===== 상대 전적: 멕시코 vs 대한민국 =====");
        TeamRecord h2h = groupA.headToHead(mexico, korea);
        System.out.printf("멕시코 기준 → %d승 %d무 %d패 (득 %d, 실 %d)%n",
            h2h.getWon(), h2h.getDrawn(), h2h.getLost(),
            h2h.getGoalsFor(), h2h.getGoalsAgainst());
    }
}
