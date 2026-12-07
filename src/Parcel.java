public abstract class Parcel {
    String description;
    int weight;
    String deliveryAddress;
    int sendDay;
    final int basePrice;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay, int basePrice){
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.basePrice = basePrice;
    }

    public void packageItem(){
        System.out.println("Посылка " + description + " упакована");
    }

    public void deliver(){
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost(){
        return (basePrice * weight);
    }
}