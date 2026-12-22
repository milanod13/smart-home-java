import myphone.model.MyPhone;

public class SmartHomeAppTest {

    public static void main(String[] args) {

        System.out.println("\nTest 1: Prepare home, phone and app");
        // Expected: home created with 2 lamps + 1 thermostat, app installed on phone

        Lamp stueLamp = new Lamp("Stuelampe", 65);
        Lamp kjokkenLamp = new Lamp("Kjøkkenlampe", 80);
        Thermostat thermo = new Thermostat("Stuethermostat", 22);

        SmartHome home = new SmartHome();
        home.register(stueLamp);
        home.register(kjokkenLamp);
        home.register(thermo);

        MyPhone phone = new MyPhone("Iphone", "13", 256, 100);

        SmartHomeApp app = new SmartHomeApp(home);
        phone.installApp(app);
        phone.listApps(); // Evidence that the app is installed


        System.out.println("\nTest 2: Start app from phone");
        // Expected: app shows the home overview
        phone.startApp(app);


        System.out.println("\nTest 3: Turn on a lamp and change brightness");
        // Expected: lamp 1 turns ON and brightness changes to 80
        app.turnOnDevice(1);
        app.setBrightness(1, 80);
        phone.startApp(app);


        System.out.println("\nTest 4: Change thermostat temperature");
        // Expected: thermostat temperature changes to 25
        app.setTemperature(3, 25);
        phone.startApp(app);


        System.out.println("\nTest 5: Schedule a device");
        // Expected: lamp 2 gets scheduled at 07:30
        app.scheduleDevice(2, 7, 30);
        phone.startApp(app);


        System.out.println("\nTest 6: Show home again (directly)");
        // Expected: all changes appear here too, proving shared objects
        home.showAll();
        // Strong proof: check the original object directly
        System.out.println("Brightness read from the original object: " + stueLamp.getBrightness());


        System.out.println("\nExtra test: Error test");
        // Expected: a) message saying device is not a lamp b) invalid device number

        // a) Wrong type: brightness on thermostat
        app.setBrightness(3, 100);
        // b) Invalid device number
        app.turnOnDevice(9);
    }
}