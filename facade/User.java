public class User{
  public static void main(String [] args){

    Dimlights lights = new Dimlights();
    SoundSystem sound = new SoundSystem();
    Tv tv = new Tv();
    HomeTheaterFacade facade = new HomeTheaterFacade(lights, sound, tv);

    facade.watchTv();

    facade.stopTv();

  }

}