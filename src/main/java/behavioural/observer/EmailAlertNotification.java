package behavioural.observer;

public class EmailAlertNotification implements NotificationAlertObserver{

    public String email;
    public StockObservableInterface stockObservable;

    public EmailAlertNotification(String email, StockObservableInterface stockObservable){
        this.email = email;
        this.stockObservable = stockObservable;
    }

    @Override
    public void update() {
        System.out.println("Notifying you to buy the stock" + email);
    }
}
