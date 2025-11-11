package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ComponentServiceComponentMgd;
import org.example.mgd.MaintenanceServiceConsumableMgd;
import org.example.mgd.ServiceMgd;
import org.example.model.*;

public class ServiceMapper {
    private static final String ID = "id";
    private static final String BASE_PRICE = "basePrice";
    private static final String NAME = "name";
    private static final String DESCRIPTION = "description";
    // Component
    private static final String COMPONENT_NAME = "componentName";
    private static final String COMPONENT_PRICE = "componentPrice";
    // Consumable
    private static final String COMPLEXITY_MODIFIER = "complexityModifier";
    private static final String CONSUMABLE_PRICE = "consumablePrice";
    private static final String CONSUMABLE_QUANTITY = "consumableQuantity";

    public static Service serviceFromMongo(ServiceMgd service) {
        if (service instanceof MaintenanceServiceConsumableMgd) {
            return serviceFromMongo((MaintenanceServiceConsumableMgd) service);
        } else if (service instanceof ComponentServiceComponentMgd) {
            return serviceFromMongo((ComponentServiceComponentMgd) service);
        } else {
            return null;
        }
    }

    public static Service serviceFromMongo(MaintenanceServiceConsumableMgd service) {
        return new MaintenanceService(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComplexityModifier(),
                new Consumable(
                        service.getPrice(),
                        service.getQuantity()
                )
        );
    }

    public static Service serviceFromMongo(ComponentServiceComponentMgd service) {
        return new ComponentService(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                new Component(
                        service.getComponentName(),
                        service.getComponentPrice()
                )
        );
    }

    public static ServiceMgd mongoFromService(Service service) {
        if (service instanceof MaintenanceService) {
            return mongoFromService((MaintenanceService) service);
        } else if (service instanceof ComponentService) {
            return mongoFromService((ComponentService) service);
        } else {
            return null;
        }
    }

    public static ServiceMgd mongoFromService(MaintenanceService service) {
        return new MaintenanceServiceConsumableMgd(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComplexityModifier(),
                service.getConsumable().getPrice(),
                service.getConsumable().getQuantity()
        );
    }

    public static ServiceMgd mongoFromService(ComponentService service) {
        return new ComponentServiceComponentMgd(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComponent().getName(),
                service.getComponent().getPrice()
        );
    }

    public static ServiceMgd documentToMgd(Document document) {
        if (document.containsKey(COMPONENT_NAME)) {
            return new ComponentServiceComponentMgd(
                    document.get(ID, Long.class),
                    document.get(BASE_PRICE, Integer.class),
                    document.get(NAME, String.class),
                    document.get(DESCRIPTION, String.class),
                    document.get(COMPONENT_NAME, String.class),
                    document.get(COMPONENT_PRICE, Float.class)
            );
        } else if (document.containsKey(COMPLEXITY_MODIFIER)) {
            return new MaintenanceServiceConsumableMgd(
                    document.get(ID, Long.class),
                    document.get(BASE_PRICE, Integer.class),
                    document.get(NAME, String.class),
                    document.get(DESCRIPTION, String.class),
                    document.get(COMPLEXITY_MODIFIER, Float.class),
                    document.get(CONSUMABLE_PRICE, Integer.class),
                    document.get(CONSUMABLE_QUANTITY, Integer.class)
            );
        } else {
            return null;
        }
    }
}
