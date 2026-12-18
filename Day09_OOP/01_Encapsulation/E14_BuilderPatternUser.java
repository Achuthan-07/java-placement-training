public class E14_BuilderPatternUser {
    static final class UserAccount {
        private final String username;
        private final String email;
        private final int age;
        private final String city;

        private UserAccount(Builder builder) {
            this.username = builder.username;
            this.email = builder.email;
            this.age = builder.age;
            this.city = builder.city;
        }

        static class Builder {
            private final String username;
            private final String email;
            private int age = 18;
            private String city = "Unknown";

            public Builder(String username, String email) {
                this.username = username;
                this.email = email;
            }

            public Builder age(int age) {
                this.age = age;
                return this;
            }

            public Builder city(String city) {
                this.city = city;
                return this;
            }

            public UserAccount build() {
                if (username == null || username.isBlank() || email == null || !email.contains("@")) {
                    throw new IllegalStateException("Invalid username or email");
                }
                if (age < 13) {
                    throw new IllegalStateException("User must be at least 13");
                }
                return new UserAccount(this);
            }
        }

        @Override
        public String toString() {
            return "UserAccount[username=" + username + ", email=" + email + ", age=" + age + ", city=" + city + "]";
        }
    }

    public static void main(String[] args) {
        UserAccount user = new UserAccount.Builder("achuthan", "achu@example.com")
                .age(21)
                .city("Chennai")
                .build();
        System.out.println(user);
    }
}
