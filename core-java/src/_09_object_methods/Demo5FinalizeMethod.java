package _09_object_methods;

public class Demo5FinalizeMethod {
    public static void main(String[] args) {
        class A {
            @Override
            protected void finalize() throws Throwable {
                System.out.println("finalize method");
            }
        }
        A ref1 = new A();
        //ref1 = null;
        A ref2 = new A();
        ref1 = ref2;

        System.gc();
    }
}
