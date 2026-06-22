package uz.imaan;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SmartHome home = new SmartHome(22, "1234");

        home.turnLightOn();
        home.setTemperature(23);
        home.changeSecurityCode("1234", "1111");





    }
}