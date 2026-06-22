package worldCalc;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;

/**
 * Group 클래스
 * 한 조(4팀)와 경기들을 보관하고, 성적·순위를 계산한다.
 */
public class Group {
    private String label;
    private List<Team> teams;
    private List<Match> matches;

    public Group(String label) {
        this.label = label;
        this.teams = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public void addTeam(Team t)   { teams.add(t); }
    public void addMatch(Match m) { matches.add(m); }

    /** 주어진 경기들만으로 한 팀의 성적을 계산 (전체/상대전적 모두 이걸로) */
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

    public TeamRecord fullRecord(Team team) {
        return computeRecord(team, matches);
    }

    // ========================================================
    //  2장: 조 순위 계산 (동점자 규칙 5-1 ~ 5-8)
    // ========================================================

    /** 동점자 규칙까지 적용한 최종 순위 (리스트의 0번이 1위) */
    public List<TeamRecord> getStandings() {
        // 1) 각 팀의 전체 성적을 구한다
        List<TeamRecord> table = new ArrayList<>();
        for (Team t : teams) table.add(fullRecord(t));

        // 2) 규칙 5-1: 승점 내림차순으로 먼저 정렬
        //    Comparator.comparingInt(...) : "이 값을 기준으로 비교해라"
        //    .reversed() : 큰 값이 앞으로 (내림차순)
        table.sort(Comparator.comparingInt(TeamRecord::getPoints).reversed());

        // 3) 승점이 같은 묶음마다 규칙 5-2 ~ 5-8을 적용
        return resolveTies(table);
    }

    /** 승점이 같은 구간을 찾아, 그 안에서 동점자 규칙으로 다시 정렬 */
    private List<TeamRecord> resolveTies(List<TeamRecord> sortedByPoints) {
        List<TeamRecord> result = new ArrayList<>();
        int i = 0;
        while (i < sortedByPoints.size()) {
            int pts = sortedByPoints.get(i).getPoints();

            // [i, j) = 승점이 pts로 같은 구간
            int j = i;
            while (j < sortedByPoints.size() && sortedByPoints.get(j).getPoints() == pts) j++;

            List<TeamRecord> tied = new ArrayList<>(sortedByPoints.subList(i, j));
            if (tied.size() > 1) sortTiedGroup(tied);  // 2팀 이상 동률일 때만
            result.addAll(tied);
            i = j;
        }
        return result;
    }

    /** 승점이 같은 팀들끼리 규칙 5-2 ~ 5-8로 순위를 정한다 */
    private void sortTiedGroup(List<TeamRecord> tied) {
        // 동점 팀들의 Team 목록
        List<Team> tiedTeams = new ArrayList<>();
        for (TeamRecord r : tied) tiedTeams.add(r.getTeam());

        // 각 팀의 '동점 팀들끼리만'의 성적 = 미니 리그 (상대 전적)
        Map<Team, TeamRecord> mini = new HashMap<>();
        for (Team t : tiedTeams) mini.put(t, miniRecord(t, tiedTeams));

        // 람다 Comparator: a가 b보다 앞서야 하면 음수, 뒤면 양수, 같으면 0
        tied.sort((a, b) -> {
            TeamRecord ma = mini.get(a.getTeam());
            TeamRecord mb = mini.get(b.getTeam());
            int c;
            // 5-2 상대전적 승점
            if ((c = mb.getPoints()         - ma.getPoints())         != 0) return c;
            // 5-3 상대전적 득실차
            if ((c = mb.getGoalDifference() - ma.getGoalDifference()) != 0) return c;
            // 5-4 상대전적 득점
            if ((c = mb.getGoalsFor()       - ma.getGoalsFor())       != 0) return c;
            // 5-5 전체 득실차
            if ((c = b.getGoalDifference()  - a.getGoalDifference())  != 0) return c;
            // 5-6 전체 득점
            if ((c = b.getGoalsFor()        - a.getGoalsFor())        != 0) return c;
            // 5-7 페어플레이 (0에 가까울수록 좋음 = 값이 클수록 좋음)
            if ((c = b.getFairPlayScore()   - a.getFairPlayScore())   != 0) return c;
            // 5-8 FIFA 랭킹 (숫자가 작을수록 강팀 → 작은 쪽이 앞)
            return a.getTeam().getFifaRank() - b.getTeam().getFifaRank();
        });
    }

    /** team이 tiedTeams 안의 팀들과만 치른 경기로 성적을 계산 */
    private TeamRecord miniRecord(Team team, List<Team> tiedTeams) {
        List<Match> amongTied = new ArrayList<>();
        for (Match m : matches) {
            if (!m.involves(team)) continue;
            Team other = (m.getHome() == team) ? m.getAway() : m.getHome();
            if (tiedTeams.contains(other)) amongTied.add(m);
        }
        return computeRecord(team, amongTied);
    }

    public List<Team> getTeams()    { return teams; }
    public List<Match> getMatches() { return matches; }
    public String getLabel()        { return label; }
}
