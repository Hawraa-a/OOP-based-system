public class FeaturePhone {
    private Integer id;
    private Boolean hasFlashlight;
    private Double screenSize;
    private String simType;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getHasFlashlight() {
        return hasFlashlight;
    }

    public void setHasFlashlight(Boolean hasFlashlight) {
        this.hasFlashlight = hasFlashlight;
    }

    public Double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(Double screenSize) {
        this.screenSize = screenSize;
    }

    public String getSimType() {
        return simType;
    }

    public void setSimType(String simType) {
        this.simType = simType;
    }

    @Override
    public String toString() {
        return "FeaturePhone{" +
                "hasFlashlight=" + hasFlashlight +
                ", id=" + id +
                ", screenSize=" + screenSize +
                ", simType='" + simType + '\'' +
                '}';
    }
}
