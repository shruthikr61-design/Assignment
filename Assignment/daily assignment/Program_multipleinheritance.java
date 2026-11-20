interface Camera {
    void takePhoto();
    void recordVideo();
}

interface MusicPlayer {
    void playMusic();
    void stopMusic();
}

class SmartPhone implements Camera, MusicPlayer {

    // Camera interface methods
    public void takePhoto() {
        System.out.println("Photo captured successfully.");
    }

    public void recordVideo() {
        System.out.println("Video recording started.");
    }

    // MusicPlayer interface methods
    public void playMusic() {
        System.out.println("Music is playing.");
    }

    public void stopMusic() {
        System.out.println("Music stopped.");
    }

    // Additional method
    public void makeCall() {
        System.out.println("Making a phone call.");
    }
}

public class Program_multipleinheritance {

	public static void main(String[] args) {

        // Create SmartPhone object
        SmartPhone phone = new SmartPhone();

        // Call all five methods
        phone.takePhoto();
        phone.recordVideo();
        phone.playMusic();
        phone.stopMusic();
        phone.makeCall();
    }

	}