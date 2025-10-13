public class ProGamingPhone extends GamingPhone{
    private String shoulderTriggers;
    private String coolingSystemType;
    private Integer displayRefreshRate;

    public String getCoolingSystemType() {
        return coolingSystemType;
    }

    public void setCoolingSystemType(String coolingSystemType) {
        this.coolingSystemType = coolingSystemType;
    }

    public Integer getDisplayRefreshRate() {
        return displayRefreshRate;
    }

    public void setDisplayRefreshRate(Integer displayRefreshRate) {
        this.displayRefreshRate = displayRefreshRate;
    }

    public String getShoulderTriggers() {
        return shoulderTriggers;
    }

    public void setShoulderTriggers(String shoulderTriggers) {
        this.shoulderTriggers = shoulderTriggers;
    }
}
