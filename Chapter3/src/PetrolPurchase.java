public class PetrolPurchase {
    private String stationLocation;
    private String petrolType;
    private int quantity;
    private double pricePerLiter;
    private double percentageDiscount;


    public PetrolPurchase(String stationLocation, String petrolType, int quantity, double pricePerLiter, double percentageDiscount){
        this.stationLocation = stationLocation;
        this.petrolType = petrolType;
        this.quantity = quantity;
        this.pricePerLiter = pricePerLiter;
        this.percentageDiscount = percentageDiscount;
    }


    public void setStationLocation(String stationLocation){
        this.stationLocation = stationLocation;
    }

    public String getStationLocation(){
        return stationLocation;
    }


}
