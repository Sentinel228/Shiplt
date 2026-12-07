public class FragileParcel extends Parcel implements Trackable {
    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay, int basePrice) {
        super(description, weight, deliveryAddress, sendDay, 3);

    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + description + " обёрнута в защитную плёнку");
        super.packageItem();
    }

    public void reportStatus(String newLocation){
        System.out.println("Хрупкая посылка " + description + " изменила местоположение на " + newLocation);
        deliveryAddress = newLocation;
    }
}
