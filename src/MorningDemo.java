import myphone.model.MyPhone;

public class MorningDemo {

    public static void main(String[] args) {

        System.out.println("\nTest 1: Set up morning scenario");
        // Expected: home with 2 lamps, 1 thermostat, 1 motion sensor

        Lamp bedroomLamp = new Lamp("Bedroom Lamp", 40);
        Lamp hallwayLamp = new Lamp("Hallway Lamp", 60);
        Thermostat thermo = new Thermostat("Morning Thermostat", 20);
        MotionSensor sensor = new MotionSensor("Entrance Sensor");

        SmartHome home = new SmartHome();
        home.register(bedroomLamp);   // device 1
        home.register(hallwayLamp);   // device 2
        home.register(thermo);        // device 3
        home.register(sensor);        // device 4

        // Two different scheduled times
        home.scheduleDevice(1, 6, 45);   // Bedroom lamp at 06:45
        home.scheduleDevice(3, 6, 30);   // Thermostat at 06:30
        home.showAll();


        System.out.println("\nTest 2: Install and start SmartHome app");
        // Expected: app installed and overview shown
        MyPhone phone = new MyPhone("Samsung", "Galaxy S20", 128, 85);
        SmartHomeApp app = new SmartHomeApp(home);
        phone.installApp(app);
        phone.listApps();   // Evidence of installation
        phone.startApp(app); // Shows overview


        System.out.println("\nTest 3: Morning actions through the app");
        // Expected: bedroom lamp ON, brightness 75, thermostat 23°C

        app.turnOnDevice(1);          // Bedroom lamp ON
        app.setBrightness(1, 75);     // More morning light

        app.setTemperature(3, 23);    // Warmer morning temperature

        phone.startApp(app);          // Show changes through the app


        System.out.println("\nTest 4: Motion sensor status");
        // Expected: sensor ON and movement detected
        sensor.turnOn();              // Sensor must be ON to detect movement
        sensor.setMotionDetected(true);

        home.showAll();               // Show sensor status


        System.out.println("\nTest 5: User leaves home (common action)");
        // Expected: all devices Off, scheduled times unchanged
        sensor.setMotionDetected(false);   // The user has left, so no more movement
        app.turnOffAll();                  // One common action: the user leaves home


        System.out.println("\nTest 6: Final status overview");
        // Expected: all devices Off, motion not detected, schedules still visible
        home.showAll();

        // Strong proof: check original object directly
        System.out.println("Brightness read from original bedroom lamp object: "
                + bedroomLamp.getBrightness());
    }
}
