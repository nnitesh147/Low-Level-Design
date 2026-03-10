package behavioural.observer;

public class MobileNotification implements NotificationAlertObserver{

    String number;
    StockObservableInterface stockObservable;

    public  MobileNotification(String number, StockObservableInterface stockObservable){
        this.number = number;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        System.out.println("Message sent to thus number" + number);
    }
}
