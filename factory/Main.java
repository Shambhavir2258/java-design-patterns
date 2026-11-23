public class Main{

    public static void main(String args[]){
        OrderService order = new OrderService();
        order.sendNotification();
        order.formatTemplate();

        DeliveryService delivery = new DeliveryService();
        delivery.sendNotification();
        
    }

} 