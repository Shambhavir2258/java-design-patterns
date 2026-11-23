package remoteproxy.localserver;

import remoteproxy.remoteserver.WeatherService;
import remoteproxy.remoteserver.Weather;

public class Weatherproxy implements Weather{
    private Weather weather;

    public Weatherproxy(){
        this.weather = new WeatherService();

    }
    @Override
    public String getWeather(){
        authenticate();
        openConnection();
        serializeRequest();

        return sendHttpRequest();

    }

    public void authenticate(){
        System.out.println("authentocating.....");
    }

    public void openConnection(){
        System.out.println("open connecting.....");
    }

    public void serializeRequest(){
        System.out.println("serialize request.....");
    }
    public String sendHttpRequest(){
        System.out.println("Sending http req");
        return weather.getWeather();
    }
}