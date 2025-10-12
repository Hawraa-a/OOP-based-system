public class FoldablePhone extends SmartPhone{
    private String foldingMechanism;
    private Integer screenDurabilityFolds;
    private Double outerDisplaySize;

    public String getFoldingMechanism() {
        return foldingMechanism;
    }

    public void setFoldingMechanism(String foldingMechanism) {
        this.foldingMechanism = foldingMechanism;
    }

    public Double getOuterDisplaySize() {
        return outerDisplaySize;
    }

    public void setOuterDisplaySize(Double outerDisplaySize) {
        this.outerDisplaySize = outerDisplaySize;
    }

    public Integer getScreenDurabilityFolds() {
        return screenDurabilityFolds;
    }

    public void setScreenDurabilityFolds(Integer screenDurabilityFolds) {
        this.screenDurabilityFolds = screenDurabilityFolds;
    }
}
