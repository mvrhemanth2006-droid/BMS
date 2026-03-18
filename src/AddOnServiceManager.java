import java.util.ArrayList;
import java.util.List;

public class AddOnServiceManager {
    private List<AddOnService> services = new ArrayList<>();

    public void addService(AddOnService service) {
        services.add(service);
    }

    public void displayServices() {
        System.out.println("\nAvailable Add-On Services:");
        for (AddOnService s : services) {
            System.out.println(s.getServiceName() + " - ₹" + s.getPrice());
        }
    }
}