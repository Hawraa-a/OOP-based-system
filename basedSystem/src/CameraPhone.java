public class CameraPhone extends SmartPhone{
    private Integer mainSensorMegapixels;
    private Integer opticalZoomLevel;
    private Boolean proModeFeatures;

    public Integer getMainSensorMegapixels() {
        return mainSensorMegapixels;
    }

    public void setMainSensorMegapixels(Integer mainSensorMegapixels) {
        this.mainSensorMegapixels = mainSensorMegapixels;
    }

    public Integer getOpticalZoomLevel() {
        return opticalZoomLevel;
    }

    public void setOpticalZoomLevel(Integer opticalZoomLevel) {
        this.opticalZoomLevel = opticalZoomLevel;
    }

    public Boolean getProModeFeatures() {
        return proModeFeatures;
    }

    public void setProModeFeatures(Boolean proModeFeatures) {
        this.proModeFeatures = proModeFeatures;
    }
}
