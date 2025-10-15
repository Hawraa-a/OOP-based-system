public class FlagshipPhone extends SmartPhone{
    private String processorModel;
    private String biometricSecurity;
    private Double wirelessChargingSpeed;

    public String getBiometricSecurity() {
        return biometricSecurity;
    }

    public void setBiometricSecurity(String biometricSecurity) {
        this.biometricSecurity = biometricSecurity;
    }

    public String getProcessorModel() {
        return processorModel;
    }

    public void setProcessorModel(String processorModel) {
        this.processorModel = processorModel;
    }

    public Double getWirelessChargingSpeed() {
        return wirelessChargingSpeed;
    }

    public void setWirelessChargingSpeed(Double wirelessChargingSpeed) {
        this.wirelessChargingSpeed = wirelessChargingSpeed;
    }
}