package org.example.ids;

import com.datastax.oss.driver.api.core.CqlIdentifier;

public abstract class ServiceIds {
    public final static CqlIdentifier  UUID = CqlIdentifier.fromCql("id");
    public static final CqlIdentifier BASE_PRICE = CqlIdentifier.fromCql("base_price");
    public static final CqlIdentifier NAME = CqlIdentifier.fromCql("name");
    public static final CqlIdentifier DESCRIPTION = CqlIdentifier.fromCql("description");
    public static final CqlIdentifier DISCRIMINATOR = CqlIdentifier.fromCql("discriminator");

    public static final CqlIdentifier COMPLEXITY_MODIFIER = CqlIdentifier.fromCql("complexity_modifier");
    public static final CqlIdentifier CONSUMABLE_PRICE = CqlIdentifier.fromCql("consumable_price");
    public static final CqlIdentifier CONSUMABLE_QUANTITY = CqlIdentifier.fromCql("consumable_quantity");

    public static final CqlIdentifier COMPONENT_NAME = CqlIdentifier.fromCql("component_name");
    public static final CqlIdentifier COMPONENT_PRICE = CqlIdentifier.fromCql("component_price");
}
