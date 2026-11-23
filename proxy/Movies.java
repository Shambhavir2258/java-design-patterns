public class Movies implements Video{
    private String filmname;

    public Movies(String filmname) throws InterruptedException{
        this.filmname = filmname;
            loadVideo();
    }
    public void loadVideo() throws InterruptedException {
        System.out.println("Video is loading");
        Thread.sleep(4000);

    }
    @Override
    public void play(){
        System.out.println("Movies is playing"+filmname);

    }

}