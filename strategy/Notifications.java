public abstract class Notifications {
   EncryptionStrategy encrytionstrategy;
   CompressionStrategy compressionstrategy;

   public Notifications(EncryptionStrategy encrytionstrategy, CompressionStrategy compressionstrategy){
    this.encrytionstrategy = encrytionstrategy;
    this.compressionstrategy = compressionstrategy;
   }

    abstract void send();

    void encrypt(){
        encrytionstrategy.encrypt();
    }

    void compress(){
        compressionstrategy.compress();
    }


}