public abstract class Network {
    String networkIpAddress;
    String defaultGateway;
    String subnetMask;
    String dnsServer;
    static int ipAssignment = 2;

    Network(String networkIpAddress,String defaultGateway, String subnetMask, String dnsServer) {
        this.networkIpAddress = networkIpAddress;
        this.defaultGateway = defaultGateway;
        this.subnetMask = subnetMask;
        this.dnsServer = dnsServer;
    }
    abstract String assignIp();

    abstract String getDnsServer();

    abstract String getSubnetMask();

    abstract String getDefaultGateway();

    String getNetworkIpAddress() { return networkIpAddress; }

}
