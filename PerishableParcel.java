public class PerishableParcel extends Parcel{
    private final int timeToLive;

    static int basePrice = 3;



    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    public PerishableParcel(int sendDay, int timeToLive){
        super(sendDay);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired() {
        return sendDay > timeToLive;
    }
}

