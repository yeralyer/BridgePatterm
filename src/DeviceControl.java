public interface DeviceControl {

    void powerOn();
    void powerOff();
    void setvolume(int volume);
    boolean isEnabled();
    String getName();

}
