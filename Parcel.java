abstract class Parcel {
    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;
    protected int basePrice;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    public Parcel(int sendDay) {
        this.sendDay = sendDay;
    }

    public Parcel() {

    }

    public void packageItem(){
        System.out.println("Посылка <<" + description + ">> упакована");
    }

    public  void deliver(){
        System.out.println("Посылка <<" + description + ">> доставлена по адресу "+ deliveryAddress);
    }

    public int calculateDeliveryCost(){
        return  weight*basePrice;
    }

}
