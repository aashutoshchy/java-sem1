package Workshop;
class Address {
    private String street;
    private String city;
    private String zipCode;

    Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public String getZipCode() {
        return zipCode;
    }

    public static void main(String[] args) {
        Address addr = new Address("Baneshwor", "Kathmandu", "44600");

        System.out.println("Street: " + addr.getStreet());
        System.out.println("City: " + addr.getCity());
        System.out.println("Zip Code: " + addr.getZipCode());
    }
}