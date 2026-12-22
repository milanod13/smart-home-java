public class Thermostat extends SmartDevice implements Schedulable {
    private int temperature = 20; // a comfortable default so the object never starts in an invalid state

    // -1 means that no time has been scheduled yet
    private int scheduledHour = -1;
    private int scheduledMinute = -1;

    // The constructor calls the setter instead of assigning directly
    public Thermostat(String device, int temperature) {
        super(device);
        setTemperature(temperature);
    }

    // Only values from 5 to 35 are accepted, so the thermostat can never be in an invalid state
    public void setTemperature(int temperature) {
        if (temperature >= 5 && temperature <= 35) {
            this.temperature = temperature;
        } else { System.out.println("Temperature must be between 5 and 35");
        }
    }

    public int getTemperature() {
        return temperature;
    }

    // The time rule lives in ScheduledTimeValidator, so it is written only once
    @Override
    public void setScheduledTime(int hour, int minute) {
        if (ScheduledTimeValidator.isValid(hour, minute)) {
            this.scheduledHour = hour;
            this.scheduledMinute = minute;
        } else {
            System.out.println("Invalid time. Use hour 0-23 and minute 0-59.");
        }
    }

    @Override
    public int getScheduledHour() {
        return scheduledHour;
    }

    @Override
    public int getScheduledMinute() {
        return scheduledMinute;
    }

    // Implements the abstract method from SmartDevice: each device type shows its own information
    @Override 
    public void showStatus() {
        System.out.println("Thermostat: " + getDevice());
        System.out.println("Status: " + getStatus());
        System.out.println("Temperature: " + temperature);

        // Only shows the schedule if a time has been set
        if (scheduledHour != -1) {
            // %02d adds a leading zero, so 7:5 is shown as 07:05
            String time = String.format("%02d:%02d", scheduledHour, scheduledMinute);
            System.out.println("Scheduled: " + time);
        }
    }
}
