public class SmartHomeTest {
    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        // Test 1a: Creating a home with three devices
        SmartDevice lamp1 = new Lamp("Stuelampe", 65);
        SmartDevice lamp2 = new Lamp("Kjøkkenlampe", 80);
        SmartDevice thermo = new Thermostat("Stuethermostat", 22);

        /* Test 1b: Registering the devices and displaying a consolidated overview
         * Expected: all registered devices in the created home show a consolidated status, all off and with the set temperatures/brightness.
         */
        home.register(lamp1);
        home.register(lamp2);
        home.register(thermo);

        System.out.println("\nTest 1: creating a home, registering devices and displaying overview."); 
        home.showAll(); 
        
        /* Test 2: Turning on some devices
         * Expected: Stuelampe and Stuethermostat show Status: On, and Kjøkkenlampe stays Off.
         */
        System.out.println("\nTest 2: Turning ON devices 1 and 3");
        home.turnOnDevice(1);
        home.turnOnDevice(3);
        home.showAll();

        /* Test 3: Turning off device 1
         * Expected: Stuelampe switches to Off, Kjøkkenlampe stays Off and Stuethermostat stays On.
         */
        System.out.println("\nTest 3: Turning OFF device 1");
        home.turnOffDevice(1);
        home.showAll();

        /* Test 4 (extra): Testing error message by giving invalid device numbers and turning on device 2
         * Expected: invalid values give the error message, Kjøkkenlampe switches to On, Stuelampe stays Off and Stuethermostat stays On.
         */
        System.out.println("\nTest 4 (extra): Testing error message and turning On Kjøkkenlampe");
        home.turnOffDevice(5);
        home.turnOnDevice(0);
        home.turnOnDevice(2);
        home.showAll();

        /* Test 5: Turning off all devices
         * Expected: Kjøkkenlampe and Stuethermostat switch to Off, and Stuelampe stays Off.
         */
        System.out.println("\nTest 5: Turning OFF all devices");
        home.turnOffAll();
        home.showAll();
    }
}
