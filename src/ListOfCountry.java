public  class ListOfCountry  extends  Country{
    ListOfCountry(String CountryName,String Currency, String  Capital, double TotalRevenue){
        super(CountryName, Currency, Capital, TotalRevenue);
    }

    public void  GetCountryList(){
        System.out.println("=================This is the list of the Country=====================");
    }
}