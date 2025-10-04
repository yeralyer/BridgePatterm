public class BasicRemote implements Remote {
    protected DeviceControl device;

    public BasicRemote(DeviceControl device) {
        this.device = device;
    }

    @Override
    public void togglePower() {
        if (device.isEnabled()) {
            device.powerOff();
        } else {
            device.powerOn();
        }
    }

    @Override
    public  void setvol(int vol) {
        device.setvolume(vol);
    }
}
