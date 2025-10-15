public class RuggedFeaturePhone extends FeaturePhone{
    private String ipRating;
    private Double dropTestHeight;
    private Integer batteryStandbyDays;

    public Integer getBatteryStandbyDays() {
        return batteryStandbyDays;
    }

    public void setBatteryStandbyDays(Integer batteryStandbyDays) {
        this.batteryStandbyDays = batteryStandbyDays;
    }

    public Double getDropTestHeight() {
        return dropTestHeight;
    }

    public void setDropTestHeight(Double dropTestHeight) {
        this.dropTestHeight = dropTestHeight;
    }

    public String getIpRating() {
        return ipRating;
    }

    public void setIpRating(String ipRating) {
        this.ipRating = ipRating;
    }
}
