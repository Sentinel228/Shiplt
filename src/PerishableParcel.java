public class PerishableParcel extends Parcel {
    private final int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay,
                            int timeToLive, int basePrice){
        super(description, weight, deliveryAddress, sendDay, 4);
        this.timeToLive = timeToLive;

    }

    public boolean isExpired(int currentDay){
        return sendDay + timeToLive < currentDay;
    }
}
