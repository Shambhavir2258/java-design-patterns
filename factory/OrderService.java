public class OrderService{
   public void sendNotification(){
   NotificationFactory factory = new EmailFactory();
   Notification notification = factory.createNotification();
   notification.send();
   }   
   
   public void formatTemplate(){
      NotificationFactory factory1 = new SmsFactory();
      Template template = factory1.createTemplate();
      template.format();

   }

}