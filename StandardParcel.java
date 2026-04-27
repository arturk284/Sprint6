public class StandardParcel extends Parcel{

    static int basePrice = 2;



    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }
    public StandardParcel(int maxWeight){
        super();

    }

    public StandardParcel(int maxWeight, String точныйВес) {
    }
}
