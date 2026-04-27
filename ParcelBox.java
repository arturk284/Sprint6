import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel>  {
    private final List<T> parcels = new ArrayList<>();
    private final int maxWeight;
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.weight <= maxWeight) {
            parcels.add(parcel);
            currentWeight += parcel.weight;
            System.out.println("Посылка <<" + parcel.description + ">>, весом "+ parcel.weight +" успешно добавлена в коробку.");
        } else {
            System.out.println("Не удалось добавить <<" + parcel.description +
                    ">>: превышен максимальный вес коробки " + maxWeight);
        }
    }

    public List<T> getAllParcels() {
        return parcels;
        }
}
