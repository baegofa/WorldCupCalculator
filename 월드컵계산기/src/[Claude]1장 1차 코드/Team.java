/**
 * Team 클래스
 * 한 국가 대표팀의 정보와 조별리그 성적을 담는다.
 */
public class Team {
    // ===== 기본 정보 =====
    private String name;      // 국가 이름
    private int fifaRank;     // FIFA 랭킹 (숫자가 작을수록 강팀, 최종 동점자 기준)

    // ===== 조별리그 누적 성적 =====
    private int won;          // 승
    private int drawn;        // 무
    private int lost;         // 패
    private int goalsFor;     // 총 득점
    private int goalsAgainst; // 총 실점

    // ===== 페어플레이 =====
    private int yellowCards;  // 경고 수
    private int redCards;     // 퇴장 수

    // 생성자: 팀을 만들 때 이름과 FIFA 랭킹을 받는다
    public Team(String name, int fifaRank) {
        this.name = name;
        this.fifaRank = fifaRank;
    }

    // ===== 계산되는 값 (저장하지 않고 그때그때 계산) =====

    /** 승점: 승 = 3점, 무 = 1점, 패 = 0점 */
    public int getPoints() {
        return won * 3 + drawn;
    }

    /** 치른 경기 수 */
    public int getPlayed() {
        return won + drawn + lost;
    }

    /** 득실차 = 득점 - 실점 */
    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    /** 페어플레이 점수: 경고 -1점, 퇴장 -3점 (0에 가까울수록 좋음) */
    public int getFairPlayScore() {
        return -(yellowCards + redCards * 3);
    }

    // ===== 성적 갱신용 메서드 =====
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

    // ===== Getter (값을 꺼내 읽기 위한 메서드) =====
    public String getName()      { return name; }
    public int getFifaRank()     { return fifaRank; }
    public int getWon()          { return won; }
    public int getDrawn()        { return drawn; }
    public int getLost()         { return lost; }
    public int getGoalsFor()     { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }
}
