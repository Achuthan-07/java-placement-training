public class I06_ConstructorExecutionOrder {
    static class GrandParent {
        GrandParent() {
            System.out.println("1. GrandParent constructor");
        }
    }

    static class Parent extends GrandParent {
        Parent(String msg) {
            System.out.println("2. Parent constructor: " + msg);
        }
    }

    static class Child extends Parent {
        Child() {
            super("called via super");
            System.out.println("3. Child constructor");
        }
    }

    public static void main(String[] args) {
        new Child();
    }
}
