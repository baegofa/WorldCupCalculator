package worldCalc;

/**
 * Team 클래스
 * 이제는 '신분증' 역할만 한다 — 이름과 FIFA 랭킹 같은, 경기와 무관한 고정 정보.
 * (승/무/패·득실 등 '성적'은 더 이상 여기 저장하지 않는다. 경기에서 계산한다.)
 */
public class Team {
    private String name;   // 국가 이름
    private int fifaRank;  // FIFA 랭킹 (최종 동점자 기준, 숫자가 작을수록 강팀)

    public Team(String name, int fifaRank) {
        this.name = name;
        this.fifaRank = fifaRank;
    }

    public String getName()  { return name; }
    public int getFifaRank() { return fifaRank; }
}
