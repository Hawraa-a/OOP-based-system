public class BasicFeaturePhone extends FeaturePhone{
    private String primaryFunction;
    private Boolean colorScreen;
    private Boolean fmRadio;

    public Boolean getColorScreen() {
        return colorScreen;
    }

    public void setColorScreen(Boolean colorScreen) {
        this.colorScreen = colorScreen;
    }

    public Boolean getFmRadio() {
        return fmRadio;
    }

    public void setFmRadio(Boolean fmRadio) {
        this.fmRadio = fmRadio;
    }

    public String getPrimaryFunction() {
        return primaryFunction;
    }

    public void setPrimaryFunction(String primaryFunction) {
        this.primaryFunction = primaryFunction;
    }
}
