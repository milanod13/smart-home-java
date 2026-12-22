# Smart Home – Java OOP

A console program in **Java** that models a smart home with lamps, thermostats and motion
sensors, controlled from a simple phone with apps.

Individual mandatory assignment 1 in *OBJ2000 Object-Oriented Programming 1* at the
University of South-Eastern Norway (USN), autumn 2026.

## What it does
- Register devices in a home and show a combined overview of their status
- Turn single devices on and off, or turn everything off when you leave home
- Set brightness on lamps and temperature on thermostats
- Schedule devices to start at a given time (with validation of the time)
- A `MyPhone` with a battery, a headset and installed apps, where `SmartHomeApp` controls the home

## OOP concepts used
| Concept | Where |
|---|---|
| Abstract class | `SmartDevice` is the base for `Lamp`, `Thermostat` and `MotionSensor` |
| Inheritance and polymorphism | Each device overrides `showStatus()`; `SmartHome` treats them all as `SmartDevice` |
| Interface | `Schedulable` is only implemented by devices that support scheduling |
| `instanceof` and safe downcasting | `SmartHome.scheduleDevice()` and `SmartHomeApp` |
| Encapsulation | Private fields with getters and validated setters |
| Composition | `MyPhone` has a `Battery`, a `Headset` and a list of `App`s |
| Packages | `myphone.model`, `myphone.app`, `myphone.accessory` |
| Static members | `MyPhone.getPhoneCount()` |

## Structure
```
src/
  SmartDevice.java            Abstract base class
  Lamp.java, Thermostat.java, MotionSensor.java
  Schedulable.java            Interface for devices that can be scheduled
  ScheduledTimeValidator.java Checks that hour and minute are valid
  SmartHome.java              Holds and controls the devices
  SmartHomeApp.java           An App that controls the SmartHome
  MorningDemo.java            Demo: a morning routine from the phone
  *Test.java                  Test programs with expected results for each part
  myphone/                    Phone, battery, headset and apps
```

## Example output
Part of the output from `MorningDemo`, after the morning routine has been run through the phone app
(bedroom lamp switched on and dimmed to 75, thermostat set to 23 °C):

```
Test 3: Morning actions through the app
SmartHome app
Home Overview
Device 1
Lamp: Bedroom Lamp
Status: On
Brightness: 75
Scheduled: 06:45
Device 2
Lamp: Hallway Lamp
Status: Off
Brightness: 60
Device 3
Thermostat: Morning Thermostat
Status: Off
Temperature: 23
Scheduled: 06:30
Device 4
Motion Sensor: Entrance Sensor
Status: Off
Movement: No motion
```

## How to run
Requires a JDK (17 or newer).

```bash
javac -d bin $(find src -name "*.java")
java -cp bin MorningDemo
```

The test programs run the same way, for example `java -cp bin SmartHomeTest`.
