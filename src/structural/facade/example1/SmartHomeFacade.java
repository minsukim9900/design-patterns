package structural.facade.example1;

public class SmartHomeFacade {
    private Thermostat thermostat;
    private Light light;
    private CoffeeMaker coffeeMaker;

    public SmartHomeFacade(Thermostat thermostat, Light light, CoffeeMaker coffeeMaker) {
        this.thermostat = thermostat;
        this.light = light;
        this.coffeeMaker = coffeeMaker;
    }

    public void wakeUp() {
        System.out.println("Waking up...");
        thermostat.setTemperature(22);
        light.on();
        coffeeMaker.brewCoffee();
    }

    public void leaveHome() {
        System.out.println("Leaving home...");
        thermostat.setTemperature(18);
        light.off();
    }
}
