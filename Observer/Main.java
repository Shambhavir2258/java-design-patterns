public class Main{
    public static void main(String[] args){
        YoutubeSubscriber subscriber1 = new YoutubeSubscriber("John", 102);
        YoutubeSubscriber subscriber2 = new YoutubeSubscriber("Joanna", 108);
        YoutubeSubscriber subscriber3 = new YoutubeSubscriber("Tish", 1029);

        ShambhaviChannel shambhaviChannel = new ShambhaviChannel();
        shambhaviChannel.subscriber(subscriber1);
        shambhaviChannel.subscriber(subscriber2);
        shambhaviChannel.subscriber(subscriber3);

        shambhaviChannel.uploadVideo("Observer Pattern", "observer.mp4");



    }
}