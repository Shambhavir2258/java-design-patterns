public class NotificationSystemDemo {

}

interface NotificationChannel {
    void sendNotification(Notification notification)
}

class SMSNotificationChannel implements NotificationChannel {
    @Override
    void sendNotification(Notification notification){

    }
}

class EmailNotificationChannel implements NotificationChannel {
    @Override
    void sendNotification(Notification notification){

    }

}

class PushNotificationChannel implements NotificationChannel {
    @Override
    void sendNotification(Notification notification){

    }
}

abstract class NotificationDecorator implements NotificationChannel{
    protected NotificationChannel wrapped;
    public NotificationDecorator(NotificationChannel wrapped){
        this.wrapped=wrapped;
    }

}

class retryDecorator extends NotificatiomDecorator{
    public retryDecorator(NotificationChannel channel){
        super(channel);
    }
    @Override
    void sendNotification(Notification notification){

    }
}
// rate limiter

class Notification {
    priavte String id;
    private String recipient;
    private String userId;
    private String message;
}

class NotificationService {
    UserPreferences userPref;
    NotificationDispatcherService dispatcher;

    void SendNotification(Notification notification){
        // flow
        /*check userPreferences and pass those preferences to notificationDispatcher*/
        List<NotificationType> userPref = userPref.getUserPreference(notification.userId)
    }
    dispatcher.submit(notification, userPref);
}
class NotificationDispatcherService{
    ExecutorService ThreadPool = Executor.newFixedThreadPools(5);
    NotificationFactory factory;
    void submit(Notification notification, List<NotificationType> userPref){
        ThreadPool.submit(() ->{
            for(NotificationType type:userPref){
                NotifictionChannel channel = factory.getChannel(type);
                channel.sendNotification(notification);
            }
        });

    }
}

enum NotificationType{
    SMS,
    PUSH,
    EMAIL
}

class userPreferences {
    Map<String, List<NotificationType>> userPref;
    List<NotificationType> getUserPreference(String UserId) {
        return userPref.get(userId);
    }
}

class NotificationFactory{
    static Map<NotificationTyep, NotificationChannel> registry;
    static NotificationChannel getChannel(NotificationType type){
        // factory to create the notification
    }
}

