public class BudgetGamingPhone extends GamingPhone{
   private Double processorClockSpeed;
   private Integer ramSize;
   private Boolean gameBoosterSoftware;

    public Boolean getGameBoosterSoftware() {
        return gameBoosterSoftware;
    }

    public void setGameBoosterSoftware(Boolean gameBoosterSoftware) {
        this.gameBoosterSoftware = gameBoosterSoftware;
    }

    public Double getProcessorClockSpeed() {
        return processorClockSpeed;
    }

    public void setProcessorClockSpeed(Double processorClockSpeed) {
        this.processorClockSpeed = processorClockSpeed;
    }

    public Integer getRamSize() {
        return ramSize;
    }

    public void setRamSize(Integer ramSize) {
        this.ramSize = ramSize;
    }
}
