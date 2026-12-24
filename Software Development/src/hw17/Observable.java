package hw17;

import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;


public class Observable<T>{

    private LinkedList<Observer<T>> observers = new LinkedList<Observer<T>>();
    private ReentrantLock lockObs = new ReentrantLock();




    public void notifyObservers(T event){
        LinkedList<Observer<T>> os;
        lockObs.lock();
        try{ os = new LinkedList<Observer<T>>(observers); }
        finally{ lockObs.unlock(); }
        os.forEach(observer -> observer.update(this, event));
    }

    public void removeObserver(Observer<T> o){
        lockObs.lock();
        try{ observers.remove(o); }
        finally{ lockObs.unlock(); }
    
    }
    
    
    
    public void addObserver(Observer<T> ob){
        lockObs.lock();
        try{ observers.add(ob); }
        finally{ lockObs.unlock(); }
	}

    public LinkedList<Observer<T>> getObservers(){
        lockObs.lock();
        try{ return new LinkedList<Observer<T>>(observers); }
        finally{ lockObs.unlock(); }
    }




    
    public void clearObservers(){
        lockObs.lock();
        try{ observers.clear(); }
        finally{ lockObs.unlock(); }
    }
    
    public int countObservers(){
        lockObs.lock();
        try{ return observers.size(); }
        finally{ lockObs.unlock(); }
        
        
    }
}
