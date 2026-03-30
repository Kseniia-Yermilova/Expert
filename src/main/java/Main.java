public class Main {
    public static void main(String[] args) {
        User user1 = new User("Nathan Arnold", 30);
        Address address1 = new Address("Dresden", "Kapellenberg", "23");
        user1.setAddress(address1);

        System.out.println("Address of user:\n" + user1.getAddress());

        System.out.println(user1.getAddress() == address1);
    }
}
