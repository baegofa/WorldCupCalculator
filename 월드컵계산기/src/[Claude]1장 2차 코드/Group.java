import java.util.List;
import java.util.ArrayList;

/**
 * Group 클래스
 * 한 조(4팀)와 그 조에서 치러진 경기들을 보관하고, 성적을 '계산'해준다.
 */
public class Group {
    private String label;          // "A", "B", ...
    private List<Team> teams;      // 이 조의 팀들
    private List<Match> matches;   // 이 조의 경기들  ← 원본 데이터!

    public Group(String label) {
        this.label = label;
        this.teams = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public void addTeam(Team t)   { teams.add(t); }
    public void addMatch(Match m) { matches.add(m); }

    /**
     * 주어진 경기 목록만 가지고 한 팀의 성적을 계산한다.
     * 이 메서드 하나가 '전체 성적'과 '상대 전적'을 모두 만들어낸다.
     * 차이는 오직 어떤 경기들을 넘기느냐 뿐이다.
     */
    public TeamRecord computeRecord(Team team, List<Match> fromMatches) {
        TeamRecord r = new TeamRecord(team);
        for (Match m : fromMatches) {
            if (!m.isPlayed() || !m.involves(team)) continue;

            boolean isHome = (m.getHome() == team);
            int scored   = isHome ? m.getHomeGoals()  : m.getAwayGoals();
            int conceded = isHome ? m.getAwayGoals()  : m.getHomeGoals();
            int yellow   = isHome ? m.getHomeYellow() : m.getAwayYellow();
            int red      = isHome ? m.getHomeRed()    : m.getAwayRed();

            r.addGoals(scored, conceded);
            r.addCards(yellow, red);
            if (scored > conceded)      r.addWin();
            else if (scored < conceded) r.addLoss();
            else                        r.addDraw();
        }
        return r;
    }

    /** 조별리그 전체 성적 (모든 경기로 계산) */
    public TeamRecord fullRecord(Team team) {
        return computeRecord(team, matches);
    }

    /** 두 팀 사이의 상대 전적 — 예전 구조로는 불가능했던 바로 그것 */
    public TeamRecord headToHead(Team team, Team opponent) {
        List<Match> onlyBetween = new ArrayList<>();
        for (Match m : matches) {
            if (m.involves(team) && m.involves(opponent)) {
                onlyBetween.add(m);
            }
        }
        return computeRecord(team, onlyBetween);
    }

    public List<Team> getTeams()    { return teams; }
    public List<Match> getMatches() { return matches; }
    public String getLabel()        { return label; }
}
