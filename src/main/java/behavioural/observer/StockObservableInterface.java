package behavioural.observer;

public interface StockObservableInterface {

    public void add(NotificationAlertObserver notificationAlertObserver);

    public void remove(NotificationAlertObserver notificationAlertObserver);

    public void notifySubscribers();

    public void setStockCount(int newStockCount);

    public int getStockCount();
}
