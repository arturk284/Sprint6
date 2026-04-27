public class FragileParcel extends Parcel implements Trackable{
    /*int weight;
    int shippingCost;
    static int basePrice = 4;
    String description = "ХРУПКАЯ";
    String deliveryAddress = "г.Москва";*/

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public void packageItem(){
        System.out.println("Посылка <<" + description + ">> обёрнута в защитную плёнку");
        super.packageItem();
    }

    @Override
    public  void reportStatus(String newLocation){
        System.out.println("Хрупкая посылка <<" + description + "> изменила местоположение на г." + newLocation);
    }


}
