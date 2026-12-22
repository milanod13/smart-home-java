import myphone.app.general.App;

public class SmartHomeApp extends App {
    private SmartHome home;

    public SmartHomeApp(SmartHome home) {
        super("SmartHome", "1.0");
        this.home = home;
    }

    @Override
    public void run() {
        System.out.println("SmartHome app");
        home.showAll();
    }

    // The app only forwards these actions: the home already knows how to do them
    public void turnOnDevice(int userNumber) {
        home.turnOnDevice(userNumber);
    }

    public void turnOffDevice(int userNumber) {
        home.turnOffDevice(userNumber);
    }

    public void scheduleDevice(int userNumber, int hour, int minute) {
        home.scheduleDevice(userNumber, hour, minute);
    }

    // Common action: turn off all devices when the user leaves home.
    public void turnOffAll() {
        home.turnOffAll();
    }

    /* Type-specific actions: only the app checks the device type, so SmartHome does
     * not need to know about Lamp or Thermostat
     */
    public void setBrightness(int userNumber, int brightness) {
        SmartDevice device = home.getDevice(userNumber);

        if (device instanceof Lamp) {
            Lamp lamp = (Lamp) device;
            lamp.setBrightness(brightness);
        } else {
            System.out.println("This device is not a lamp, brightness cannot be changed.");
        }
    }

    public void setTemperature(int userNumber, int temperature) {
        SmartDevice device = home.getDevice(userNumber);

        if (device instanceof Thermostat) {
            Thermostat thermostat = (Thermostat) device;
            thermostat.setTemperature(temperature);
        } else {
            System.out.println("This device is not a thermostat, temperature cannot be changed.");
        }
    }
}
