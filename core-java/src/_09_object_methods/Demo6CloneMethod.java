package _09_object_methods;

public class Demo6CloneMethod {
    public static void main(String[] args) throws CloneNotSupportedException {
        class Product implements Cloneable {
            int id;
            String name;
            int price;

            public Product(int id, String name, int price) {
                this.id = id;
                this.name = name;
                this.price = price;
            }

            @Override
            protected Object clone() throws CloneNotSupportedException {
                return super.clone();
            }
        }
        Product p1 = new Product(1, "mobile", 30000);
        Product p2 = (Product) p1.clone();
        System.out.println(p1.hashCode());
        System.out.println(p2.hashCode());
    }
}
