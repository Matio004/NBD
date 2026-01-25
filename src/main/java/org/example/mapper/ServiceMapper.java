package org.example.mapper;

import org.bson.Document;
import org.example.mgd.ComponentServiceMgd;
import org.example.mgd.MaintenanceServiceMgd;
import org.example.mgd.ServiceMgd;
import org.example.model.*;
import org.example.redis.ComponentServiceRedis;
import org.example.redis.MaintenanceServiceRedis;
import org.example.redis.ServiceRedis;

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
        if (service instanceof MaintenanceServiceMgd) {
            return serviceFromMongo((MaintenanceServiceMgd) service);
        } else if (service instanceof ComponentServiceMgd) {
            return serviceFromMongo((ComponentServiceMgd) service);
        } else {
            return null;
        }
    }

    public static Service serviceFromMongo(MaintenanceServiceMgd service) {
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

    public static Service serviceFromMongo(ComponentServiceMgd service) {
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
        return new MaintenanceServiceMgd(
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
        return new ComponentServiceMgd(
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
            return new ComponentServiceMgd(
                    document.get(ID, Long.class),
                    document.get(BASE_PRICE, Integer.class),
                    document.get(NAME, String.class),
                    document.get(DESCRIPTION, String.class),
                    document.get(COMPONENT_NAME, String.class),
                    document.get(COMPONENT_PRICE, Double.class)
            );
        } else if (document.containsKey(COMPLEXITY_MODIFIER)) {
            return new MaintenanceServiceMgd(
                    document.get(ID, Long.class),
                    document.get(BASE_PRICE, Integer.class),
                    document.get(NAME, String.class),
                    document.get(DESCRIPTION, String.class),
                    document.get(COMPLEXITY_MODIFIER, Double.class),
                    document.get(CONSUMABLE_PRICE, Integer.class),
                    document.get(CONSUMABLE_QUANTITY, Integer.class)
            );
        } else {
            return null;
        }
    }

    public static Document mgdToDocument(ServiceMgd service) {
        if (service == null) return null;
        Document doc = new Document("id", service.getId())
                .append("basePrice", service.getBasePrice())
                .append("name", service.getName())
                .append("description", service.getDescription());

        if (service instanceof ComponentServiceMgd cs) {
            doc.append("componentName", cs.getComponentName())
                    .append("componentPrice", cs.getComponentPrice());
        } else if (service instanceof MaintenanceServiceMgd ms) {
            doc.append("complexityModifier", ms.getComplexityModifier())
                    .append("consumablePrice", ms.getPrice())
                    .append("consumableQuantity", ms.getQuantity());
        }
        return doc;
    }

    public static ServiceRedis redisFromMongo(ServiceMgd service) {
        if (service instanceof MaintenanceServiceMgd) {
            return redisFromMongo((MaintenanceServiceMgd) service);
        } else if (service instanceof ComponentServiceMgd) {
            return redisFromMongo((ComponentServiceMgd) service);
        } else {
            return null;
        }
    }

    public static ServiceRedis redisFromMongo(MaintenanceServiceMgd service) {
        return new MaintenanceServiceRedis(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComplexityModifier(),
                service.getPrice(),
                service.getQuantity()
        );
    }

    public static ServiceRedis redisFromMongo(ComponentServiceMgd service) {
        return new ComponentServiceRedis(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComponentName(),
                service.getComponentPrice()
        );
    }

    public static ServiceMgd mongoFromRedis(ServiceRedis service) {
        if (service instanceof MaintenanceServiceRedis) {
            return mongoFromRedis((MaintenanceServiceRedis) service);
        } else if (service instanceof ComponentServiceRedis) {
            return mongoFromRedis((ComponentServiceRedis) service);
        } else {
            return null;
        }
    }

    public static ServiceMgd mongoFromRedis(MaintenanceServiceRedis service) {
        return new MaintenanceServiceMgd(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComplexityModifier(),
                service.getPrice(),
                service.getQuantity()
        );
    }

    public static ServiceMgd mongoFromRedis(ComponentServiceRedis service) {
        return new ComponentServiceMgd(
                service.getId(),
                service.getBasePrice(),
                service.getName(),
                service.getDescription(),
                service.getComponentName(),
                service.getComponentPrice()
        );
    }
}
