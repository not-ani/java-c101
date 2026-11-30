public class Restaurant {
    private String name;
    private double value1;
    private double value2;
    private double value3;
    private double value4;
    private String hoursOpen;

    public Restaurant(String name, double value1, double value2, double value3, double value4,
            String hoursOpen) {
        this.name = name;
        this.value1 = value1;
        this.value2 = value2;
        this.value3 = value3;
        this.value4 = value4;
        this.hoursOpen = hoursOpen;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getValue1() {
        return value1;
    }

    public void setValue1(double value1) {
        this.value1 = value1;
    }

    public double getValue2() {
        return value2;
    }

    public void setValue2(double value2) {
        this.value2 = value2;
    }

    public double getValue3() {
        return value3;
    }

    public void setValue3(double value3) {
        this.value3 = value3;
    }

    public double getValue4() {
        return value4;
    }

    public void setValue4(double value4) {
        this.value4 = value4;
    }

    public String getHoursOpen() {
        return hoursOpen;
    }

    public void setHoursOpen(String hoursOpen) {
        this.hoursOpen = hoursOpen;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\n"
                + "Value 1: " + value1 + "\n"
                + "Value 2: " + value2 + "\n"
                + "Value 3: " + value3 + "\n"
                + "Value 4: " + value4 + "\n"
                + "Hours open: " + hoursOpen;
    }
}
