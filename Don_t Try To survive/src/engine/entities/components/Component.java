package engine.entities.components;

import engine.entities.Entity;

public abstract class Component {
    protected Entity owner;

    public void setOwner(Entity owner) {
        this.owner = owner;
    }

    public abstract void update();
}