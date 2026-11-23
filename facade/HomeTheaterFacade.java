public class HomeTheaterFacade {
    Dimlights lights;
    SoundSystem sound;
    Tv tv;

public HomeTheaterFacade(Dimlights lights, SoundSystem sound, Tv tv) {
      this.lights = lights;
      this.sound = sound;
      this.tv = tv;
}

public void watchTv(){
    lights.lightsBright();
    sound.SoundSystemOn();
    tv.tvOn();
}

public void stopTv(){
    lights.lightsDim();
    sound.SoundSystemOff();
    tv.tvOff();

}
 
}