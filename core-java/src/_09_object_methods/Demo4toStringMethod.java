package _09_object_methods;

public class Demo4toStringMethod {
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

            @Override
            public String toString() {
                return "Product{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", price=" + price +
                        '}';
            }
        }
        Product p1 = new Product(1, "mobile", 30000);
        System.out.println(p1.toString());//_09_object_methods.Demo4toStringMethod$1Product@8efb846
        System.out.println(p1);//_09_object_methods.Demo4toStringMethod$1Product@8efb846
        System.out.println(
                p1.getClass().getName()
                        +"@"+
                Integer.toHexString(p1.hashCode()));



    }
}
