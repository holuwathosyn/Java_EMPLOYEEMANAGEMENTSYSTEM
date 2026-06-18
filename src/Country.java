public  class Country {
    private String CountryName;
    private  String Currency;
    private  String  Capital;
    private  double TotalRevenue;
    public  Country (String CountryName,String Currency, String  Capital, double TotalRevenue){
        this.CountryName =CountryName;
        this.Currency=Currency;
        this.Capital=Capital;
        this.TotalRevenue = TotalRevenue;
    }
    public String GETCountryName(){
        return  CountryName;
    }
    public  String GETCurrency(){
        return  Currency;
    }
    public  String  GETCapital(){
        return  Capital;
    }
    public  double  GETTotalRevenue(){
        return  TotalRevenue;
    }
}