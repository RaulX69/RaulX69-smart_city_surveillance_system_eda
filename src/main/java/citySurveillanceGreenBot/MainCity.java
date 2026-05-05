package citySurveillanceGreenBot;

import org.greenrobot.eventbus.EventBus;
import java.util.ArrayList;
import java.util.List;

public class MainCity {
    public static void main(String[] args) throws InterruptedException {
        EventBus eventBus = EventBus.getDefault();

        TrafficPolice trafficPolice = new TrafficPolice(eventBus);
        NavigationApp app = new NavigationApp();
        LocalPolice localPolice = new LocalPolice();
        CityInfoDashboard dashboard = new CityInfoDashboard();

        eventBus.register(trafficPolice);
        eventBus.register(app);
        eventBus.register(localPolice);
        eventBus.register(dashboard);

        List<Runnable> cameras = new ArrayList<>();

        cameras.add(new SpeedCamera(eventBus, "CAM_S1", "Blv. Vasile Parvan"));
        cameras.add(new SpeedCamera(eventBus, "CAM_S2", "Calea Aradului"));
        cameras.add(new SpeedCamera(eventBus, "CAM_S3", "Str. Michelangelo"));

        cameras.add(new TrafficCamera(eventBus, "CAM_T1", "Piata 700"));
        cameras.add(new TrafficCamera(eventBus, "CAM_T2", "Calea Sagului"));
        cameras.add(new TrafficCamera(eventBus, "CAM_T3", "Complex Studentesc"));

        cameras.add(new PublicCamera(eventBus, "CAM_P1", "Parcul Central", EnvironmentType.PARK));
        cameras.add(new PublicCamera(eventBus, "CAM_P2", "Parcul Botanic", EnvironmentType.PARK));
        cameras.add(new PublicCamera(eventBus, "CAM_P3", "Piata Unirii", EnvironmentType.STREET));
        cameras.add(new PublicCamera(eventBus, "CAM_P4", "Piata Victoriei", EnvironmentType.STREET));

        List<Thread> threads = new ArrayList<>();
        System.out.println("--- Se pornesc " + cameras.size() + " camere de supraveghere simultan ---");

        for (Runnable camera : cameras) {
            Thread t = new Thread(camera);
            threads.add(t);
            t.start();
        }


        System.out.println("--- Orașul este monitorizat pentru 20 secunde... ---\n");
        Thread.sleep(20000);

        System.out.println("\n--- Se opresc camerele... ---");
        for (Thread t : threads) {
            t.interrupt();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("--- Simularea s-a încheiat. Date Dashboard: ---");
        dashboard.displayInfo();
    }
}