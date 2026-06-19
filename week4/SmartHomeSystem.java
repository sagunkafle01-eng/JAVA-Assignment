package week4;
class Device {

	String deviceName;

	Device(String deviceName) {
		this.deviceName = deviceName;
	}

	void operate() {
		System.out.println(deviceName + " is operating.");
	}
}

class Light extends Device {

	Light(String deviceName) {
		super(deviceName);
	}

	@Override
	void operate() {
		System.out.println(deviceName + " light is now ON.");
	}
}

class Thermostat extends Device {

	int temperature;

	Thermostat(String deviceName, int temperature) {
		super(deviceName);
		this.temperature = temperature;
	}

	@Override
	void operate() {
		System.out.println(deviceName + " temperature set to " + temperature + " degrees.");
	}
}

class SecurityCamera extends Device {

	SecurityCamera(String deviceName) {
		super(deviceName);
	}

	@Override
	void operate() {
		System.out.println(deviceName + " started recording.");
	}
}

public class SmartHomeSystem {

	public static void main(String[] args) {

		Device[] devices = {
			new Light("Living Room Light"),
			new Thermostat("Main Thermostat", 22),
			new SecurityCamera("Front Door Camera")
		};

		for (Device d : devices) {
			d.operate();
		}
	}
}