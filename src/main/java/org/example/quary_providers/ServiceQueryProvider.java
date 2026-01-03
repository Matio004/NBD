package org.example.quary_providers;

import com.datastax.oss.driver.api.core.CqlIdentifier;
import com.datastax.oss.driver.api.core.CqlSession;
import com.datastax.oss.driver.api.core.PagingIterable;
import com.datastax.oss.driver.api.core.cql.Row;
import com.datastax.oss.driver.api.mapper.MapperContext;
import com.datastax.oss.driver.api.mapper.entity.EntityHelper;
import com.datastax.oss.driver.api.querybuilder.QueryBuilder;
import com.datastax.oss.driver.api.querybuilder.relation.Relation;
import com.datastax.oss.driver.api.querybuilder.select.Select;
import org.example.ids.ServiceIds;
import org.example.model.ComponentService;
import org.example.model.MaintenanceService;
import org.example.model.Service;

import java.util.UUID;

import static com.datastax.oss.driver.api.querybuilder.QueryBuilder.literal;

public class ServiceQueryProvider {
    private final CqlSession session;
    private final EntityHelper<MaintenanceService> maintenanceServiceEntityHelper;
    private final EntityHelper<ComponentService> componentServiceEntityHelper;

    public ServiceQueryProvider(
            MapperContext context,
            EntityHelper<MaintenanceService> maintenanceServiceEntityHelper,
            EntityHelper<ComponentService> componentServiceEntityHelper
    ) {
        this.session = context.getSession();
        this.maintenanceServiceEntityHelper = maintenanceServiceEntityHelper;
        this.componentServiceEntityHelper = componentServiceEntityHelper;
    }

    public void create(Service service) {
        session.execute(
                switch (service.getDiscriminator()) {
                    case "maintenance" -> {
                        MaintenanceService maintenanceService = (MaintenanceService) service;
                        yield session.prepare(maintenanceServiceEntityHelper.insert().build())
                                .bind()
                                .setUuid(ServiceIds.UUID, maintenanceService.getId())
                                .setInt(ServiceIds.BASE_PRICE, maintenanceService.getBasePrice())
                                .setString(ServiceIds.NAME, maintenanceService.getName())
                                .setString(ServiceIds.DESCRIPTION, maintenanceService.getDescription())
                                .setString(ServiceIds.DISCRIMINATOR, maintenanceService.getDiscriminator())
                                .setDouble(ServiceIds.COMPLEXITY_MODIFIER, maintenanceService.getComplexityModifier())
                                .setInt(ServiceIds.CONSUMABLE_PRICE, maintenanceService.getConsumablePrice())
                                .setInt(ServiceIds.CONSUMABLE_QUANTITY, maintenanceService.getConsumableQuantity());
                    }
                    case "component" -> {
                        ComponentService componentService = (ComponentService) service;
                        yield session.prepare(componentServiceEntityHelper.insert().build())
                                .bind()
                                .setUuid(ServiceIds.UUID, componentService.getId())
                                .setInt(ServiceIds.BASE_PRICE, componentService.getBasePrice())
                                .setString(ServiceIds.NAME, componentService.getName())
                                .setString(ServiceIds.DESCRIPTION, componentService.getDescription())
                                .setString(ServiceIds.DISCRIMINATOR, componentService.getDiscriminator())
                                .setString(ServiceIds.COMPONENT_NAME, componentService.getComponentName())
                                .setDouble(ServiceIds.COMPONENT_PRICE, componentService.getComponentPrice());
                    }
                    default -> throw new IllegalArgumentException("Unknown discriminator");
                }
        );
    }

    public Service findServiceByUUID(UUID id) {
        Select select = QueryBuilder
                .selectFrom(CqlIdentifier.fromCql("service"))
                .all()
                .where(Relation.column(ServiceIds.UUID).isEqualTo(literal(id)));
        Row row = session.execute(select.build()).one();
        if (row == null) {
            return null;
        }
        return switch (row.getString(ServiceIds.DISCRIMINATOR)) {
            case "maintenance" -> getMaintenanceService(row);
            case "component" -> getComponentService(row);
            default -> throw new IllegalStateException("Unexpected value: " + row.getString(ServiceIds.DISCRIMINATOR));
        };
    }

    public PagingIterable<Service> findAllServices() {
        Select select = QueryBuilder
                .selectFrom(CqlIdentifier.fromCql("service"))
                .all();
        return session.execute(select.build()).map(
                row -> switch (row.getString(ServiceIds.DISCRIMINATOR)) {
                    case "maintenance" -> getMaintenanceService(row);
                    case "component" -> getComponentService(row);
                    default -> throw new IllegalStateException("Unexpected value: " + row.getString(ServiceIds.DISCRIMINATOR));
            }
        );
    }

    private Service getMaintenanceService(Row service) {
        return new MaintenanceService(
                service.getUuid(ServiceIds.UUID),
                service.getInt(ServiceIds.BASE_PRICE),
                service.getString(ServiceIds.NAME),
                service.getString(ServiceIds.DESCRIPTION),
                service.getDouble(ServiceIds.COMPLEXITY_MODIFIER),
                service.getInt(ServiceIds.CONSUMABLE_PRICE),
                service.getInt(ServiceIds.CONSUMABLE_QUANTITY)
        );
    }

    private Service getComponentService(Row service) {
        return new ComponentService(
                service.getUuid(ServiceIds.UUID),
                service.getInt(ServiceIds.BASE_PRICE),
                service.getString(ServiceIds.NAME),
                service.getString(ServiceIds.DESCRIPTION),
                service.getString(ServiceIds.COMPONENT_NAME),
                service.getDouble(ServiceIds.COMPONENT_PRICE)
        );
    }
}
