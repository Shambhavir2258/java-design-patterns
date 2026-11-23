public class PushNotification extends Notifications {

    public PushNotification(EncryptionStrategy encrytionstrategy, CompressionStrategy compressionstrategy){
    super(encrytionstrategy, compressionstrategy);

   }
    @Override
    public void send(){
        System.out.println("push notification");
    }

}