package worldCalc;

/**
 * Match 클래스
 * 두 팀 간의 한 경기에 대한 '완전한 기록'. 이게 우리 프로그램의 원본 데이터다.
 * 득점뿐 아니라 카드(경고/퇴장)까지 담아 페어플레이 점수도 여기서 나오게 한다.
 */
public class Match {
    private Team home;        // 홈 팀
    private Team away;        // 원정 팀
    private int homeGoals;    // 홈 팀 득점
    private int awayGoals;    // 원정 팀 득점
    

    // 카드 (페어플레이 점수 계산용)
    private int homeYellow, homeRed;  // 홈 팀 경고/퇴장
    private int awayYellow, awayRed;  // 원정 팀 경고/퇴장

    private boolean played;   // 경기가 실제로 진행됐는지 (Step 3 시뮬레이션에서 사용)

    public Match(Team home, Team away) {
        this.home = home;
        this.away = away;
        this.played = false;
    }

    /** 경기 스코어를 입력하면 '진행됨' 상태가 된다 */
    public void setResult(int homeGoals, int awayGoals) {
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
        this.played = true;
    }

    /** 카드 정보를 입력한다 (선택) */
    public void setCards(int homeYellow, int homeRed, int awayYellow, int awayRed) {
        this.homeYellow = homeYellow;
        this.homeRed = homeRed;
        this.awayYellow = awayYellow;
        this.awayRed = awayRed;
    }

    /** 이 경기에 특정 팀이 참가했는가? */
    public boolean involves(Team t) {
        return home == t || away == t;
    }

    // ===== Getter =====
    public Team getHome()      { return home; }
    public Team getAway()      { return away; }
    public int getHomeGoals()  { return homeGoals; }
    public int getAwayGoals()  { return awayGoals; }
    public int getHomeYellow() { return homeYellow; }
    public int getHomeRed()    { return homeRed; }
    public int getAwayYellow() { return awayYellow; }
    public int getAwayRed()    { return awayRed; }
    public boolean isPlayed()  { return played; }
}
