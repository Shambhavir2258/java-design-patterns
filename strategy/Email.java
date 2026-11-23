public class Email extends Notifications {
   public Email(EncryptionStrategy encrytionstrategy, CompressionStrategy compressionstrategy){
    super(encrytionstrategy, compressionstrategy);

   }
    
    @Override
    public void send(){
        System.out.println("Email sent");
    }

}