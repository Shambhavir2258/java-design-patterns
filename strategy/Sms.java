public class Sms extends Notifications {
    public Sms(EncryptionStrategy encrytionstrategy, CompressionStrategy compressionstrategy){
    super(encrytionstrategy, compressionstrategy);

   }
    @Override
    public void send(){
        System.out.println("sms sent");
    }


}