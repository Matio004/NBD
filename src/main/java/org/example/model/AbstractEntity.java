package org.example.model;

import jakarta.persistence.*;
import org.junit.platform.engine.UniqueId;
import java.io.Serializable;

@MappedSuperclass
public abstract class AbstractEntity implements Serializable {
    @Embedded
    @AttributeOverride(name = "uuid", column = @Column(name = "entityId"))
    private UniqueId entityId;

    @Version
    @Column(name = "version")
    private long version;
}
