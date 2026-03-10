package behavioural.observer;

public class Store {
    public static void main(String[] args){
        StockObservableInterface stockObservable = new IphoneStockObservable();

        NotificationAlertObserver observer1 = new EmailAlertNotification("n@n" , stockObservable);
        NotificationAlertObserver observer2 = new EmailAlertNotification("a@a" , stockObservable);
        NotificationAlertObserver observer3 = new MobileNotification("1231" , stockObservable);
        NotificationAlertObserver observer4 = new MobileNotification("241234" , stockObservable);

        stockObservable.add(observer1);
        stockObservable.add(observer2);
        stockObservable.add(observer3);
        stockObservable.add(observer4);


        stockObservable.setStockCount(10);


    }
}
