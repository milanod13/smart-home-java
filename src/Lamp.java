public class Lamp extends SmartDevice implements Schedulable {
    
    // Default value so the lamp never starts in an invalid state
    private int brightness = 70;

    // -1 means that no time has been scheduled yet
    private int scheduledHour = -1;
    private int scheduledMinute = -1;
    
    // The constructor calls the setter instead of assigning directly, so the value is validated
    public Lamp(String device, int brightness) {
        super(device);
        setBrightness(brightness);
    }

    // Only values from 1 to 100 are accepted, so the lamp can never be in an invalid state
    public void setBrightness(int brightness) {
        if (brightness >= 1 && brightness <= 100) {
            this.brightness = brightness;
        } else { System.out.println("Brightness must be between 1 and 100");
        }
    }

    public int getBrightness() {
        return brightness;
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
        System.out.println("Lamp: " + getDevice());
        System.out.println("Status: " + getStatus());
        System.out.println("Brightness: " + brightness);

        // Only shows the schedule if a time has been set
        if (scheduledHour != -1) {
            // %02d adds a leading zero, so 7:5 is shown as 07:05
            String time = String.format("%02d:%02d", scheduledHour, scheduledMinute);
            System.out.println("Scheduled: " + time);
        }
    }
}
