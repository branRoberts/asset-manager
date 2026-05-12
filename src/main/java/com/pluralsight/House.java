package com.pluralsight;

public class House extends Asset {
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;


    public House(String description, String dateAcquired, double originalCost,String address, int condition, int squareFoot, int lotSize) {
        super(description, dateAcquired, originalCost);
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    @Override
    public double getValue() {
        double ratePerSquareFeet;

        if (condition == 1) {
            ratePerSquareFeet = 180.00;
        } else if (condition == 2) {
            ratePerSquareFeet = 130.00;
        } else if (condition == 3) {
            ratePerSquareFeet = 90.00;
        } else if (condition == 4) {
            ratePerSquareFeet = 80.00;
        } else {
            ratePerSquareFeet = 0.00;
        }

        return (squareFoot * ratePerSquareFeet) + (lotSize * 0.25);
    }
}
