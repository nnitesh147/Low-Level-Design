package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class IphoneStockObservable implements StockObservableInterface{

    private List<NotificationAlertObserver> observers = new ArrayList<>();
    private int stockCount = 0;


    @Override
    public void add(NotificationAlertObserver notificationAlertObserver) {
        observers.add(notificationAlertObserver);
    }

    @Override
    public void remove(NotificationAlertObserver notificationAlertObserver) {
        observers.remove(notificationAlertObserver);
    }

    @Override
    public void notifySubscribers() {
        observers.forEach(NotificationAlertObserver::update);
    }

    @Override
    public void setStockCount(int newStockCount) {
        if(stockCount == 0){
            notifySubscribers();
        }
        stockCount += newStockCount;
    }

    @Override
    public int getStockCount() {
        return stockCount;
    }
}
