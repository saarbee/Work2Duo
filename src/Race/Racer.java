package Race;

public class Racer implements Runnable{
    private static int globalId = 1;
    private int id;
    private int speed;
    private Track track;

    public Racer(int speed, Track track) {
        this.id = globalId++;
        this.track = track;
        if (speed < 1 || speed > 10) {
            System.out.println("Error: speed must be between 1 and 10. Using speed 1.");
            speed = 1;
        }
        this.speed = speed;
    }

    public void go() {
        Thread.currentThread().setPriority(speed);
        for (int i = 1; i <= 100; i++) {
            System.out.println("Runner " + id + " ran " + i + " meters");
        }
        track.finish(id);
    }

    @Override
    public void run() {
        go();
    }
}
