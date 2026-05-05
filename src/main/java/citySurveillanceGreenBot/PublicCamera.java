package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;

import java.util.Random;

public class PublicCamera extends Camera implements Runnable{
    private final EnvironmentType environment;
    private final Random random = new Random();
    private volatile boolean running = true;

    public PublicCamera(EventBus eventBus, String ID, String location, EnvironmentType environment) {
        super(eventBus, ID, location);
        this.environment = environment;
    }

    public void run()
    {
        while(running)
        {
            try {
                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("cigarette");

                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("bottle");

                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("napkins");

                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("banana");

                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("bubble gum");

                Thread.sleep(1000 + random.nextInt(2000));
                garbageThrown("paper bag");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void garbageThrown(String garbage)
    {
        GarbageEvent event = new GarbageEvent(ID, location, environment, garbage);
        eventBus.post(event);
    }
}
