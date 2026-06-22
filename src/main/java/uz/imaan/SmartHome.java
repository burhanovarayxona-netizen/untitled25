package uz.imaan;

public class SmartHome {
    private int temperature;
    private boolean isLightOn;
    private String securityCode;

    public SmartHome(int temperature, String securityCode) {
        this.temperature = temperature;
        this.securityCode = securityCode;
        this.isLightOn = false;
    }
    public void turnLightOn() {
        isLightOn = true;
        System.out.println("yoqildi");
    }
    public void turnLightOff() {
        isLightOn = false;
        System.out.println("o'chdi");
    }
    public void setTemperature(int temp) {
        if (temp >= 10 && temp <= 35) {
            temperature = temp;
        } else {
            System.out.println("notogri");

        }

    }
    public void changeSecurityCode(String oldCode, String newCode) {
        if (securityCode.equals(oldCode)) {
            securityCode = newCode;
            System.out.println("o'zgartrildi");
        } else {
            System.out.println("eski kod notogri");
        }
    }
}
