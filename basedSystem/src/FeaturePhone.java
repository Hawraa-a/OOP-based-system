public class FeaturePhone extends Phone{
    private Boolean hasFlashlight;
    private Double screenSize;
    private String simType;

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
                ", screenSize=" + screenSize +
                ", simType='" + simType + '\'' +
                '}';
    }
}