import java.util.ArrayList;

public class SmartHomeSchedulingTest {

    public static void main(String[] args) {

        SmartHome home = new SmartHome();

        Lamp lamp = new Lamp("Stuelampe", 65);
        Thermostat thermo = new Thermostat("Stuethermostat", 22);
        MotionSensor sensor = new MotionSensor("GangSensor");

        home.register(lamp);
        home.register(thermo);
        home.register(sensor);

        System.out.println("\nTest 1: Register and show devices");
        // Expected: lamp, thermostat, sensor without “Scheduled”.
        home.showAll();

        System.out.println("\nTest 2: Schedule lamp and thermostat");
        // Expected: lamp and thermostat show their scheduled times.
        home.scheduleDevice(1, 7, 0);   // Lamp
        home.scheduleDevice(2, 6, 30);  // Thermostat
        home.showAll();

        System.out.println("\nTest 3: Sensor state");
        // Expected: while the sensor is off, an error message is shown and it stays "No motion".
        System.out.println("Sensor still Off.");
        sensor.setMotionDetected(true);   // sensor is still off
        home.showAll();
    
        System.out.println("\nSensor is now On.");
        // Expected: After turning it on, it shows "Detected"
        sensor.turnOn();
        sensor.setMotionDetected(true);
        home.showAll();

        System.out.println("\nTest 4: Schedule all schedulable devices");
        // Expected: lamp and thermostat updated to new time.
        ArrayList<Schedulable> schedulables = new ArrayList<>();
        schedulables.add(lamp);
        schedulables.add(thermo);

        for (Schedulable s : schedulables) {
            s.setScheduledTime(9, 15);
        }

        home.showAll();

        System.out.println("\nTest 5: Error cases");
        // Expected: sensor → “does not support scheduling”
        home.scheduleDevice(3, 10, 0);

        // Expected: invalid time → message, previous time remains unchanged
        home.scheduleDevice(1, 25, 70);  // Lamp invalid time
        home.showAll();
    }
}
