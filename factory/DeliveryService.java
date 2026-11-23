public class DeliveryService{
   public void sendNotification(){
   NotificationFactory factory = new SmsFactory();
   Notification notification = factory.createNotification();
   notification.send();
   }       

}