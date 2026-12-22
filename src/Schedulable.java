/* A capability that only some devices have (e.g. not the motion sensor).
 * An interface lets unrelated device types share it without adding scheduling code to SmartDevice.
 */
interface Schedulable {
    void setScheduledTime(int hour, int minute);
    int getScheduledHour();
    int getScheduledMinute();
}