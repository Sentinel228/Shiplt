public class StandardParcel extends Parcel {
    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay, int basePrice) {
        super(description, weight, deliveryAddress, sendDay, 2);

    }
}
