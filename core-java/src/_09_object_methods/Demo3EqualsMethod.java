package _09_object_methods;

public class Demo3EqualsMethod {
    public static void main(String[] args) {
        class Product {
            int id;
            String name;
            int price;

            public Product(int id, String name, int price) {
                this.id = id;
                this.name = name;
                this.price = price;
            }
        }
        Product p1 = new Product(1, "mobile", 30000);
        Product p2 = new Product(1, "mobile", 30000);
        Product p3 = p2;
        Product p4 = p1;

        System.out.println(p1 == p2);//false
        System.out.println(p1.equals(p2));//false

        System.out.println(p2 == p3);//true
        System.out.println(p2.equals(p3));//true

        System.out.println(p1 == p4);//true
        System.out.println(p1.equals(p4));//true


    }
}
