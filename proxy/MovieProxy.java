public class MovieProxy implements Video{
    private String filmname;
    private Video video;

    public MovieProxy(String filmname){
        this.filmname = filmname;
        System.out.println("proxy object created");
    }

    @Override 
    public void play() throws InterruptedException  {
        if(video == null){     
            video = new Movies(filmname);
        }
        video.play();
        
       
    }


}