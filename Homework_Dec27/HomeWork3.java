
interface Device {
    boolean isEnabled();
    void disable();
    void enable();
    int getVolume();
    void setVolume(int percent);
    int getChannel();
    void setChannel(int channel);
    void printStatus();
}

class Radio implements Device {
    boolean onOff = false;
    int volume = 30;
    int channel = 1;

    @Override public boolean isEnabled() { return onOff; }
    @Override public void disable() { onOff = false; }
    @Override public void enable() { onOff = true; }
    @Override public int getVolume() { return volume; }
    @Override public void setVolume(int percent) { this.volume = percent; }
    @Override public int getChannel() { return channel; }
    @Override public void setChannel(int channel) { this.channel = channel; }
    @Override public void printStatus() { System.out.println("Radio is On?: " + onOff + " Volume Level: " + volume + ", Channel: " + channel); }
}

class Tv implements Device {
    boolean onOff = false;
    int volume = 50;
    int channel = 5;

    @Override public boolean isEnabled() {
         return onOff;
         }
    @Override public void disable() {
         onOff = false; 
        }
    @Override public void enable() { 
        onOff = true; 
    }
    @Override public int getVolume() { 
        return volume;

     }
    @Override public void setVolume(int percent) { 
        this.volume = percent; 
    }
    @Override public int getChannel() { 
        return channel;
     }
    @Override public void setChannel(int channel) { 
        this.channel = channel;
     }
    @Override public void printStatus() { System.out.println("TV On?: " + onOff + " Sonud: " + volume + ", Channel: " + channel); }
}


interface Remote {
    void power();
    void volumeUp();
    void volumeDown();
    void channelUp();
    void channelDown();
}

class BasicRemote implements Remote {
    protected Device device; 

    public BasicRemote(Device device) {
        this.device = device;
    }

    @Override
    public void power() {
        if (device.isEnabled()) device.disable();
        else device.enable();
    }
    @Override public void volumeUp() { device.setVolume(device.getVolume() + 10); }
    @Override public void volumeDown() { device.setVolume(device.getVolume() - 10); }
    @Override public void channelUp() { device.setChannel(device.getChannel() + 1); }
    @Override public void channelDown() { device.setChannel(device.getChannel() - 1); }
}

class AdvancedRemote extends BasicRemote {
    public AdvancedRemote(Device device) {
        super(device);
    }

    public void mute() {
        System.out.println("Muted");
        device.setVolume(0);
    }
}

public class HomeWork3 {
    public static void main(String[] args) {
        Device tv = new Tv();
        Device radio = new Radio();

        System.out.println("--- Basic Remote test on Tv ---");
        BasicRemote basicRemote = new BasicRemote(tv);
        basicRemote.power();
        basicRemote.volumeUp();
        tv.printStatus();

        System.out.println("--- Advanced Remote test on Radio ---");
        AdvancedRemote advancedRemote = new AdvancedRemote(radio);
        advancedRemote.power();
        advancedRemote.mute();
        radio.printStatus();
    }
}