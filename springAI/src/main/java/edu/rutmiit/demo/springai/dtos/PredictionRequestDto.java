package edu.rutmiit.demo.springai.dtos;

public class PredictionRequestDto {

    private String property_type;
    private String places;
    private String currency;

    private double surface_total_in_m2;
    private double surface_covered_in_m2;
    private double price_aprox_usd;
    private double price_aprox_local_currency;

    public PredictionRequestDto() {}

    public String getProperty_type() { return property_type; }
    public void setProperty_type(String property_type) { this.property_type = property_type; }

    public String getPlaces() { return places; }
    public void setPlaces(String places) { this.places = places; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public double getSurface_total_in_m2() { return surface_total_in_m2; }
    public void setSurface_total_in_m2(double surface_total_in_m2) { this.surface_total_in_m2 = surface_total_in_m2; }

    public double getSurface_covered_in_m2() { return surface_covered_in_m2; }
    public void setSurface_covered_in_m2(double surface_covered_in_m2) { this.surface_covered_in_m2 = surface_covered_in_m2; }

    public double getPrice_aprox_usd() { return price_aprox_usd; }
    public void setPrice_aprox_usd(double price_aprox_usd) { this.price_aprox_usd = price_aprox_usd; }

    public double getPrice_aprox_local_currency() { return price_aprox_local_currency; }
    public void setPrice_aprox_local_currency(double price_aprox_local_currency) { this.price_aprox_local_currency = price_aprox_local_currency; }

    @Override
    public String toString() {
        return "PredictionRequestDto{" +
                "property_type='" + property_type + '\'' +
                ", places='" + places + '\'' +
                ", currency='" + currency + '\'' +
                ", surface_total_in_m2=" + surface_total_in_m2 +
                ", surface_covered_in_m2=" + surface_covered_in_m2 +
                ", price_aprox_usd=" + price_aprox_usd +
                ", price_aprox_local_currency=" + price_aprox_local_currency +
                '}';
    }
}
