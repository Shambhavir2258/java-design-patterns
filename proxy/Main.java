public class Main{
    public static void main(String[] args) throws InterruptedException{
        Video video = new MovieProxy("Pride and Prejudice");
        Video video2 = new MovieProxy("The Chronicles of Narnia");
        Video video3 = new MovieProxy("Emma");


        video.play();
        video2.play();
        video3.play();

        video.play();
        video2.play();
        video3.play();



    } 

}