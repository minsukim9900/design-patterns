package structural.facade.example1;

public class Main {
    public static void main(String[] args) {
        Thermostat thermostat = new Thermostat();
        Light light = new Light();
        CoffeeMaker coffeeMaker = new CoffeeMaker();

        SmartHomeFacade smartHome = new SmartHomeFacade(thermostat, light, coffeeMaker);

        smartHome.wakeUp();
        smartHome.leaveHome();
    }
}
