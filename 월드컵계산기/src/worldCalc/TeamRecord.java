package worldCalc;

/**
 * TeamRecord 클래스
 * 어떤 팀의 '계산된 성적'을 담는 그릇.
 * Group이 경기들을 훑어서 이 값을 채워준다.
 * - 전체 경기로 채우면 → 조별리그 전체 성적
 * - 두 팀 사이 경기만으로 채우면 → 상대 전적
 */
public class TeamRecord {
    private Team team;
    private int won, drawn, lost;
    private int goalsFor, goalsAgainst;
    private int yellowCards, redCards;

    public TeamRecord(Team team) {
        this.team = team;
    }

    // ===== 누적용 (Group이 경기 하나하나 반영할 때 호출) =====
    public void addWin()  { won++; }
    public void addDraw() { drawn++; }
    public void addLoss() { lost++; }
    public void addGoals(int scored, int conceded) {
        goalsFor += scored;
        goalsAgainst += conceded;
    }
    public void addCards(int yellow, int red) {
        yellowCards += yellow;
        redCards += red;
    }

    // ===== 계산값 =====
    public int getPoints()         { return won * 3 + drawn; }
    public int getGoalDifference() { return goalsFor - goalsAgainst; }
    public int getFairPlayScore()  { return -(yellowCards + redCards * 3); }
    public int getPlayed()         { return won + drawn + lost; }

    // ===== Getter =====
    public Team getTeam()        { return team; }
    public int getWon()          { return won; }
    public int getDrawn()        { return drawn; }
    public int getLost()         { return lost; }
    public int getGoalsFor()     { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }
}
