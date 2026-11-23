public class Main{
    public static void main(String [] args){
        Notifications email = new Email(new AESEncryption(), new ZipCompression());
        email.encrypt();
        email.compress();

                Notifications sms = new Sms(new RSAEncryption(), new GzipCompression());
                sms.encrypt();
                sms.compress();

    }
}