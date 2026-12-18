public class E10_ConstructorChainingThis {
    static class UserProfile {
        private static int totalUsers = 0;
        private final String username;
        private final String role;
        private final boolean active;

        public UserProfile(String username) {
            this(username, "USER");
        }

        public UserProfile(String username, String role) {
            this(username, role, true);
        }

        public UserProfile(String username, String role, boolean active) {
            this.username = username;
            this.role = role;
            this.active = active;
            totalUsers++;
        }

        public static int getTotalUsers() {
            return totalUsers;
        }

        @Override
        public String toString() {
            return username + " (" + role + ", active=" + active + ")";
        }
    }

    public static void main(String[] args) {
        UserProfile u1 = new UserProfile("achu");
        UserProfile u2 = new UserProfile("admin", "ADMIN", true);
        System.out.println(u1);
        System.out.println(u2);
        System.out.println("Total objects created: " + UserProfile.getTotalUsers());
    }
}
