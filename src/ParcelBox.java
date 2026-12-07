import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private int maxWeight;
    private int currentWeight = 0;
    private ArrayList<T> parcels;
    public ParcelBox(int maxWeight){
        this.maxWeight = maxWeight;
        parcels = new ArrayList<>();
    }

    public boolean addParcel(T parcel){
        if (maxWeight >= parcel.weight + currentWeight){
            parcels.add(parcel);
            currentWeight += parcel.weight;
            System.out.println(parcel.description + " успешно добавлено в коробку.");
            return true;
        } else{
            System.out.println("В коробке не хватает места, превышен лимит!");
            return false;
        }
    }

    public void getAllParcels(){
        for(T parcel : parcels){
            System.out.println(parcel.description);
        }
    }
}
