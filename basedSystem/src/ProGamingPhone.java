public class ProGamingPhone extends GamingPhone{
    private Boolean shoulderTriggers;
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

    public Boolean getShoulderTriggers() {
        return shoulderTriggers;
    }

    public void setShoulderTriggers(Boolean shoulderTriggers) {
        this.shoulderTriggers = shoulderTriggers;
    }
}
