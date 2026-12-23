public class YoutubeSubscriber implements Subscriber{
    private String name;
    private int id;

    public YoutubeSubscriber(String name, int id) {
        this.name = name;
        this.id = id;

    }
    public void update(ShambhaviChannel shambhaviChannel){
        System.out.println("Received video " +shambhaviChannel.getVideoTitle()+" filename:"+shambhaviChannel.getVideoFileName()+" update notification by"+name);
    }
    
}