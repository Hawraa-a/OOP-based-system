public class SeniorFeaturePhone extends FeaturePhone{
    private Boolean largeButtonSize;
    private Boolean sosButton;
    private Boolean hearingAidCompatibility;

    public Boolean getHearingAidCompatibility() {
        return hearingAidCompatibility;
    }

    public void setHearingAidCompatibility(Boolean hearingAidCompatibility) {
        this.hearingAidCompatibility = hearingAidCompatibility;
    }

    public Boolean getLargeButtonSize() {
        return largeButtonSize;
    }

    public void setLargeButtonSize(Boolean largeButtonSize) {
        this.largeButtonSize = largeButtonSize;
    }

    public Boolean getSosButton() {
        return sosButton;
    }

    public void setSosButton(Boolean sosButton) {
        this.sosButton = sosButton;
    }
}
