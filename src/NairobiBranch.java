public class NairobiBranch extends Network {
    final String password = "12345";
    NairobiBranch() {
     super("192.168.0.","192.168.0.1", "255.255.255.0", "8.8.8.8");
    }
    void dhcpRequest(String userPassword) {
        if (userPassword.equals(password)) {
            System.out.println("successful, New IP address has been assigned: " + assignIp() +
                    "\nthe default gateway: "+ defaultGateway +
                    "\nsubnetMask: " + subnetMask +
                    "\nDNS server: " + dnsServer);
        }
        else System.out.println("incorrect password, no connection is established");
    }
    @Override
    String assignIp() {  return networkIpAddress + ipAssignment++; }

    @Override
    String getDnsServer() { return dnsServer; }

    @Override
    String getSubnetMask() {  return subnetMask;  }

    @Override
    String getDefaultGateway() {  return defaultGateway;  }
}
