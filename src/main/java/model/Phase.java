package model;

public class Phase {

    private int id;
    private String name;
    private int phaseOrder;

    public Phase() {
    }

    public Phase(int id, String name, int phaseOrder) {
        this.id = id;
        this.name = name;
        this.phaseOrder = phaseOrder;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPhaseOrder() {
        return phaseOrder;
    }

    public void setPhaseOrder(int phaseOrder) {
        this.phaseOrder = phaseOrder;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (pořadí " + phaseOrder + ")";
    }
}
