public class SmsFactory implements NotificationFactory{
    @Override 
    public Notification createNotification(){
        return new SmsNotification();
    }

    public Template createTemplate(){
        return new SmsTemplate();
    }
}