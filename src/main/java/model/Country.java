package model;

public class Country {

    private String alphaCode;
    private String name;

    public Country() {
    }

    public Country(String alphaCode, String name) {
        this.alphaCode = alphaCode;
        this.name = name;
    }

    public String getAlphaCode() {
        return alphaCode;
    }

    public void setAlphaCode(String alphaCode) {
        this.alphaCode = alphaCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return alphaCode + " - " + name;
    }
}
