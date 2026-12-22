public class SmartDeviceTest {
    public static void main(String[] args) {
        Lamp lamp = new Lamp("Stuelampe", 65);
        SmartDevice stueLamp = lamp;   // same lamp through common type

        Thermostat thermoConcrete = new Thermostat("Stuethermostat", 22);
        SmartDevice thermo = thermoConcrete;   // same thermostat through common type


        /* Test 1: inheritance and polymorphism
         * Expected: turnOn()/turnOff() work on both devices (inherited from SmartDevice), 
         * and showStatus() prints different info depending on the actual object (polymorphism).
         */
        System.out.println("\nTest 1: inheritance and polymorphism");

        System.out.println("a) showing initial status");
        // Expected: both devices Off, brightness 65 and temperature 22
        stueLamp.showStatus();
        thermo.showStatus();

        System.out.println("\nb) Turning devices on");
        // Expected: both devices On, same brightness and temperature as before
        stueLamp.turnOn();
        thermo.turnOn();

        stueLamp.showStatus();
        thermo.showStatus();


        System.out.println("\nc) Changing brightness and temperature");
        // Expected: the lamp shows brightness 80, the thermostat shows temperature 25, both devices On

        lamp.setBrightness(80);
        thermoConcrete.setTemperature(25);

        stueLamp.showStatus();
        thermo.showStatus();

        System.out.println("\nd) Turning devices Off");
        // Expected: both devices Off, brightness 80 and temperature 25 kept
        stueLamp.turnOff();
        thermo.turnOff();

        stueLamp.showStatus();
        thermo.showStatus();

        /*  Test 2: valid and invalid values
         * Expected: Valid values are accepted, while invalid values give the error message and the values stay unchanged.
         */
        System.out.println("\nTest 2: valid and invalid values");
        System.out.println("a) brightness");
        Lamp testLamp = new Lamp("Testlampe", 75);
        Thermostat testThermo = new Thermostat("Testthermostat", 18);

        testLamp.setBrightness(80); // valid
        System.out.println("After valid value: " + testLamp.getBrightness());

        testLamp.setBrightness(200); // invalid
        System.out.println("After invalid value: " + testLamp.getBrightness());

        System.out.println("\nb) Temperature");
        testThermo.setTemperature(21); // valid
        System.out.println("After valid value: " + testThermo.getTemperature());

        testThermo.setTemperature(3); // invalid
        System.out.println("After invalid value: " + testThermo.getTemperature());

        /* Test 3: invalid initial value
         * Expected: Error message and the objects get the default values 70 brightness and 20 celsius temperature.
         */
        System.out.println("\nTest 3: invalid initial value");
        SmartDevice soveromLamp = new Lamp("Soveromlampe", 200);
        SmartDevice thermoSrom = new Thermostat("SoveromThermostat", 55);

        soveromLamp.turnOn();
        thermoSrom.turnOn();

        soveromLamp.showStatus();
        thermoSrom.showStatus();
    }
}
