package _09_object_methods;

import java.lang.reflect.Method;

public class Demo1GetClass {
    public static void main(String[] args) {
        class A {
            int x, y, z;

             void m1() {
            }

             void m2() {
            }

             void m3() {
            }
        }
        A ref = new A();
        Class<? extends A> metadata = ref.getClass();
        System.out.println(metadata.getName());
        Method[] methods = metadata.getMethods();
        for (Method method : methods) {
            System.out.println(method.getName());
        }
    }
}
