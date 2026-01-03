import org.example.Config;
import org.example.model.Client;
import org.example.model.MaintenanceService;
import org.example.model.Service;
import org.example.model.ServiceRequest;

void main(String[] args) {
    /*UUID uuid = UUID.fromString("949536d1-0376-4dad-b7bc-0eeb48b23546");

    Client client = new Client(uuid, "a", "a", "1", "1");

    try (Config config = new Config()) {
        var c = config.getClientManager();
        var s = config.getServiceManager();
        var sr = config.getServiceRequestManager();


        c.addClient(client);
        Service service = new MaintenanceService(UUID.randomUUID(), 1, "service1", "opis", 1.5, 12, 2);
        s.addService(service);
        //sr.endRequest(new ServiceRequest(UUID.fromString("aa1a4437-238e-48c0-a3d6-5ffaa234a1db"), Instant.now(), client.getId(), service.getId()));
        //System.out.println(s.findService(client.getId()));
        ServiceRequest request = new ServiceRequest(UUID.randomUUID(), Instant.now(), client.getId(), service.getId());
        sr.newRequest(request);
        System.out.println(sr.findRequest(request.getId()));
        System.out.println(sr.findRequestByClient(uuid));
    }*/
}