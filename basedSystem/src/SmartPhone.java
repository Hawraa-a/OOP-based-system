public class SmartPhone extends Phone{
    private String operatingSystem;
    private Integer cameraMp;
    private Integer batteryCapacity;

    public Integer getCameraMp() {
        return cameraMp;
    }

    public void setCameraMp(Integer cameraMp) {
        this.cameraMp = cameraMp;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }

    public void setOperatingSystem(String operatingSystem) {
        this.operatingSystem = operatingSystem;
    }

    public Integer getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Integer batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public String toString() {
        return "SmartPhone { " +
                ", OS = '" + operatingSystem + '\'' +
                ", Camera = " + cameraMp + "MP" +
                ", Battery = " + batteryCapacity + "mAh" +
                " }";
    }
}