interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic(String song);
}

interface GPS {
    void getLocation();
}

class SmartPhone implements Camera, MusicPlayer, GPS {
    public void takePhoto() {
        System.out.println("Photo taken!");
    }

    public void playMusic(String song) {
        System.out.println("Playing: " + song);
    }

    public void getLocation() {
        System.out.println("Your location is: Dhaka, Bangladesh");
    }

    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.playMusic("Imagine - John Lennon");
        phone.getLocation();
    }
}