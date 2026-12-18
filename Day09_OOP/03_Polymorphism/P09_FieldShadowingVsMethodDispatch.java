public class P09_FieldShadowingVsMethodDispatch {
    static class Base {
        int value = 10;

        int getValue() {
            return value;
        }
    }

    static class Derived extends Base {
        int value = 99;

        @Override
        int getValue() {
            return value;
        }
    }

    public static void main(String[] args) {
        Base obj = new Derived();
        System.out.println("Field (compile-time ref type): " + obj.value);      // 10
        System.out.println("Method (runtime object type): " + obj.getValue()); // 99
    }
}
