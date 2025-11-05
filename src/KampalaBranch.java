public class KampalaBranch extends Network {
    final String password = "he123";
    KampalaBranch() {
        super("192.168.1.","192.168.1.1", "255.255.255.0", "8.8.8.8");
    }
    void dhcpRequest(String inputPassword) {
        if (inputPassword.equals(password)) {
            System.out.println("successful, new IP address has been assigned: " + assignIp() +
                            "\nthe default gateway: "+ defaultGateway +
                            "\nsubnetMask: " + subnetMask +
                            "\nDNS server: " + dnsServer);
        }
        else System.out.println("incorrect password, no connection is established");
    }
    @Override
    String getDnsServer() { return dnsServer;    }

    @Override
    String getSubnetMask() {return subnetMask; }

    @Override
    String getDefaultGateway() {   return defaultGateway;   }

    @Override
    String assignIp() { return networkIpAddress + ipAssignment++; }
}
