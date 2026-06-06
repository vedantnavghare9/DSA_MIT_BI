class TravelAgencies{
    private int regno;
    private String packagename;
    private int price;
    private boolean flightFacility;

    TravelAgencies(int regno, String packagename, int price, boolean flightFacility){
        this.regno = regno;
        this.packagename = packagename;
        this.price = price;
        this.flightFacility = flightFacility;

    }

    int regno(){
        return regno;
    }
    void setregno(int regno){
        this.regno = regno;
    }
    String packagename(){
        return packagename;
    }
    void setpackagename(String packagename){
        this.packagename = packagename;
    }
    int price(){
        return price;
    }
    void setprice(int price){
        this.price = price;
    }
    boolean flightFacility(){
        return flightFacility;
    }
    void setflightFacility(boolean flightFacility){
        this.flightFacility = flightFacility;
    }


}
public class Tcsipa1 {
    static void findAgencyWithHighestPackagePrice(TravelAgencies[] arr){
        int max= 0;
    
        for(TravelAgencies agency : arr){
            if(agency.getPrice()>max){
                max = agency.getPrice();

            }
        }
        return max;
    }
    static TravelAgencies[] agencyDetailforGivenIdAndType(TravelAgencies arr, int regno, String packageType)
    public static void main(String[] args) {
        
    }
}
