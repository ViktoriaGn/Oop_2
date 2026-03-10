public class Address {
    private final String city;
    private final String street;
    private final String house;
    private final int floor;

    public Address(String city, String street, String house, int floor) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floor = floor;
    }

    public String getCity() { return city; }
    public int getFloor() { return floor; }

    @Override
    public String toString() {
        return city + ", " + street + ", " + house + ", " + floor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Address that)) return false;
        return floor == that.floor &&
                city.equals(that.city) &&
                street.equals(that.street) &&
                house.equals(that.house);
    }

    @Override
    public int hashCode() {
        return city.hashCode() + street.hashCode() + house.hashCode() + floor;
    }
}

