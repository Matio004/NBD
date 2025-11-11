package org.example.model;



public class ComponentService extends Service {
    private Component component;


    public ComponentService(long id, int basePrice, String name, String description, Component component) {
        super(id, basePrice, name, description);
        this.component = component;
    }

    public Component getComponent() {
        return component;
    }
}
