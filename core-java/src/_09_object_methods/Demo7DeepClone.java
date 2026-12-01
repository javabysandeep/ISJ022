package _09_object_methods;

public class Demo7DeepClone {
    public static void main(String[] args) throws CloneNotSupportedException {
        class Address implements Cloneable {
            String street;
            String city;

            public Address(String street, String city) {
                this.street = street;
                this.city = city;
            }

            @Override
            protected Object clone() throws CloneNotSupportedException {
                return super.clone();
            }

            @Override
            public String toString() {
                return "Address{" +
                        "street='" + street + '\'' +
                        ", city='" + city + '\'' +
                        '}';
            }
        }
        class Person implements Cloneable {
            int id;
            String name;
            Address address;

            public Person(int id, String name, Address address) {
                this.id = id;
                this.name = name;
                this.address = address;
            }

            @Override
            protected Object clone() throws CloneNotSupportedException {
                Person p = (Person) super.clone();
                p.address = (Address) this.address.clone();
                return p;
            }

            @Override
            public String toString() {
                return "Person{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", address=" + address +
                        '}';
            }
        }
        Address address = new Address("JM road", "Pune");
        Person p1 = new Person(1, "Vikas", address);
        Person p2 = (Person) p1.clone();
        System.out.println(p1);
        System.out.println(p2);
    }
}
