package remoteproxy.remoteserver;

public class WeatherService implements Weather{
    @Override 
    public String getWeather(){
        System.out.println("fetching the weather data");
        return"it's 20 degrees";
    }
}