package _09_object_methods;

public class Demo2HashCodeMethod {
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

        System.out.println(p1.hashCode());//149928006
        System.out.println(p2.hashCode());//713338599
        System.out.println(p3.hashCode());//713338599

        p1.equals(p2);

    }
}
