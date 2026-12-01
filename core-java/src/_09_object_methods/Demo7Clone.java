package _09_object_methods;

public class Demo7Clone {
    public static void main(String[] args) throws CloneNotSupportedException {
        class Address {
            String street;
            String city;

            public Address(String street, String city) {
                this.street = street;
                this.city = city;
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
                return super.clone();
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
        Address address = new Address("jm road", "pune");
        Person p1 = new Person(1, "vikas", address);
        Person p2 = (Person) p1.clone();
        p1.address.city= "Mumbai";
        System.out.println(p1);
        System.out.println(p2);
    }
}
