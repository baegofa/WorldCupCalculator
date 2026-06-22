/**
 * Match 클래스
 * 두 팀 간의 한 경기를 나타낸다.
 */
public class Match {
    private Team home;        // 홈 팀
    private Team away;        // 원정 팀
    private int homeGoals;    // 홈 팀 득점
    private int awayGoals;    // 원정 팀 득점
    private boolean played;   // 경기가 실제로 진행됐는지 (나중에 시뮬레이션에서 사용)

    // 아직 결과가 없는 '예정된' 경기를 만든다
    public Match(Team home, Team away) {
        this.home = home;
        this.away = away;
        this.played = false;
    }

    /** 경기 결과를 입력한다 */
    public void setResult(int homeGoals, int awayGoals) {
        this.homeGoals = homeGoals;
        this.awayGoals = awayGoals;
        this.played = true;
    }

    // ===== Getter =====
    public Team getHome()      { return home; }
    public Team getAway()      { return away; }
    public int getHomeGoals()  { return homeGoals; }
    public int getAwayGoals()  { return awayGoals; }
    public boolean isPlayed()  { return played; }
}
