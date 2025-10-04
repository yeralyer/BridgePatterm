public class SmartSpeaker implements DeviceControl {
    private boolean on = false;
    private int volume = 0;

    @Override
    public void powerOn() {
        on = true;
        System.out.println("SmartSpeaker is on");
    }

    @Override
    public void powerOff() {
        on = false;
        System.out.println("SmartSpeaker is of");
    }

    @Override
    public boolean isEnabled() {
        return on;
    }

    @Override
    public void setvolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("volume SmartSpeaker: " + this.volume);
    }

    @Override
    public String getName(){
       return "SmartSpeaker";
    }
}
