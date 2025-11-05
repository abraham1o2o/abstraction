public class Main {
    public static void main(String[] args) {
        NairobiBranch usr1 = new NairobiBranch();
        usr1.dhcpRequest("12345");

        NairobiBranch usr2 = new NairobiBranch();
        usr2.dhcpRequest("123455");

        KampalaBranch user1 = new KampalaBranch();
        user1.dhcpRequest("he123");

        KampalaBranch user2 = new KampalaBranch();
        user2.dhcpRequest("he123");
    }
}
