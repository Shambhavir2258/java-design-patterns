public class EmailFactory implements NotificationFactory{
    public Notification createNotification(){
        return new EmailNotification();
    }

    public Template createTemplate(){
        return new EmailTemplate();
    }

}