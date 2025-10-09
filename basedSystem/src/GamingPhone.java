public class GamingPhone {
    private Integer id;
    private Integer refreshRate;
    private String gpu;
    private Integer chargingSpeed;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getChargingSpeed() {
        return chargingSpeed;
    }

    public void setChargingSpeed(Integer chargingSpeed) {
        this.chargingSpeed = chargingSpeed;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public Integer getRefreshRate() {
        return refreshRate;
    }

    public void setRefreshRate(Integer refreshRate) {
        this.refreshRate = refreshRate;
    }

    @Override
    public String toString() {
        return "GamingPhone{" +
                "chargingSpeed=" + chargingSpeed +
                ", id=" + id +
                ", refreshRate=" + refreshRate +
                ", gpu='" + gpu + '\'' +
                '}';
    }
}
