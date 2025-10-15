public class CloudGamingPhone extends GamingPhone{
    private String wifiStandard;
    private String g5BandSupport;
    private String subscriptionBundle;

    public String getG5BandSupport() {
        return g5BandSupport;
    }

    public void setG5BandSupport(String g5BandSupport) {
        this.g5BandSupport = g5BandSupport;
    }

    public String getSubscriptionBundle() {
        return subscriptionBundle;
    }

    public void setSubscriptionBundle(String subscriptionBundle) {
        this.subscriptionBundle = subscriptionBundle;
    }

    public String getWifiStandard() {
        return wifiStandard;
    }

    public void setWifiStandard(String wifiStandard) {
        this.wifiStandard = wifiStandard;
    }
}
