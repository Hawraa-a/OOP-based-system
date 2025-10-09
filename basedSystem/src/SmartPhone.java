public class SmartPhone {
    private Integer id;
    private String operatingSystem;
    private Integer cameraMp;
    private Integer batteryCapacity;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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
                "ID = " + id +
                ", OS = '" + operatingSystem + '\'' +
                ", Camera = " + cameraMp + "MP" +
                ", Battery = " + batteryCapacity + "mAh" +
                " }";
    }
}