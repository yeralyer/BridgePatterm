import java.util.Scanner;

public class Controller {
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("Choose device: \n1-TV\n2-Radio\n3-smartspeaker ");
        int choice = scanner.nextInt();

        DeviceControl device;
        if (choice == 1) {
            device = new TV();
        }
        if (choice == 2) {
            device = new Radio();
        } else {
            device = new SmartSpeaker();
        }

        Remote remote = new BasicRemote(device);

        runMenu(device, remote);
    }

    private void runMenu(DeviceControl device, Remote remote) {
        while (true) {
            System.out.println("Controlling: " + device.getName());
            System.out.println("1. on/off");
            System.out.println("2. set volume");
            System.out.println("0. exit");

            int cmd = scanner.nextInt();
            handleCommand(cmd, remote);
        }
    }

    private void handleCommand(int cmd, Remote remote) {
        switch (cmd) {
            case 1:
                remote.togglePower();
                break;
            case 2:
                System.out.print("enter volume 0-100: ");
                int vol = scanner.nextInt();
                remote.setvol(vol);
                break;
            case 0:
                System.out.println("End");
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Error");
                break;
        }
    }
}
