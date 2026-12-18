import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class E12_DefensiveCopyTeam {
    static class ProjectTeam {
        private final String teamName;
        private final List<String> members = new ArrayList<>();

        public ProjectTeam(String teamName) {
            this.teamName = teamName;
        }

        public void addMember(String member) {
            if (member != null && !member.isBlank()) {
                members.add(member);
            }
        }

        public List<String> getMembers() {
            return Collections.unmodifiableList(new ArrayList<>(members));
        }

        public String getTeamName() {
            return teamName;
        }
    }

    public static void main(String[] args) {
        ProjectTeam team = new ProjectTeam("Alpha");
        team.addMember("Achu");
        team.addMember("Kiran");

        List<String> view = team.getMembers();
        try {
            view.add("Intruder");
        } catch (UnsupportedOperationException ex) {
            System.out.println("Blocked external mutation on " + team.getTeamName());
        }
        System.out.println("Members: " + team.getMembers());
    }
}
