import java.util.ArrayList;

public class SmartHome {
    private ArrayList<SmartDevice> devices = new ArrayList<>();

    // Register a new device
    public void register(SmartDevice device) {
        devices.add(device);
    }

    // Show all devices and their status
    public void showAll() {
        System.out.println("Home Overview");
        for (int i = 0; i < devices.size(); i++) {
            SmartDevice d = devices.get(i);
            System.out.println("Device " + (i + 1)); // Printing the index strating at 1 (user-friendly approach)
            d.showStatus();
        }
    }

    // Turn on a selected device
    public void turnOnDevice(int userNumber) {
        int i = userNumber - 1; // Obtaining the correct index number

        if (i >= 0 && i < devices.size()) {
            devices.get(i).turnOn();
        } else {
            System.out.println("Invalid device number");
        }
    }

    // Turn off a selected device
    public void turnOffDevice(int userNumber) {
        int i = userNumber - 1; // Obtaining the correct index number

        if (i >= 0 && i < devices.size()) {
            devices.get(i).turnOff();
        } else {
            System.out.println("Invalid device number");
        }
    }

    // Turn off all devices
    public void turnOffAll() {
        for (SmartDevice d : devices) {
            d.turnOff();
        }
    }

    // Works with any Schedulable device, so SmartHome does not need to know about Lamp or Thermostat
    public void scheduleDevice(int userNumber, int hour, int minute) {

        int index = userNumber - 1;

        if (index < 0 || index >= devices.size()) {
            System.out.println("Invalid device number");
            return;
        }

        SmartDevice device = devices.get(index);

        if (device instanceof Schedulable) {

            // Safe downcast: only after instanceof has confirmed the type
            Schedulable schedulableDevice = (Schedulable) device;

            schedulableDevice.setScheduledTime(hour, minute);

        } else {
            System.out.println("This device does not support scheduling.");
        }
    }

    // Returns the device chosen by the user
    public SmartDevice getDevice(int userNumber) {
        int i = userNumber - 1;

        // Same range check used in turnOnDevice / turnOffDevice
        if (i >= 0 && i < devices.size()) {
            return devices.get(i);
        } else {
            System.out.println("Invalid device number");
            return null; // null means “no device exists for that number”
        }
    }


}
