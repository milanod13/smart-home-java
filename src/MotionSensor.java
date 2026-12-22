// It doesn't need to implement Schedulable because it doesn't need to be scheduled
public class MotionSensor extends SmartDevice {

    private boolean motionDetected = false;

    public MotionSensor(String device) {
        super(device);
    }

    // Simulates the real sensor: the test calls this to say whether motion was detected
    public void setMotionDetected(boolean detected) {
        // A realistic sensor only detects movement when it is ON
        if (isOn()) {
            this.motionDetected = detected;
        } else {
            System.out.println("The sensor is off and cannot detect motion");
        }
    }

    public boolean isMotionDetected() {
        return motionDetected;
    }

    // Implements the abstract method from SmartDevice
    @Override
    public void showStatus() {
        System.out.println("Motion Sensor: " + getDevice());
        System.out.println("Status: " + getStatus());

        if (motionDetected) {
            System.out.println("Movement: Detected");
        } else {
            System.out.println("Movement: No motion");
        }
    }
}
