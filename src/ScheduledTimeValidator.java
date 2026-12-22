// The only place where the time rule lives, shared by all schedulable devices.
public class ScheduledTimeValidator {
    public static boolean isValid(int hour, int minute) {
        return hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59;
    }
}
