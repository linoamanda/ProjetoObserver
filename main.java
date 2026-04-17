import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;


class Subject {
  
  private List<Observer> observers = new ArrayList<Observer>();
  
  public void addObserver(Observer observer) {
    observers.add(observer);
  }
  
  public void removeObserver(Observer observer) {
    observers.remove(observer);
  }
  
  public void notifyObservers() {
    Iterator<Observer> it = observers.iterator();
    while (it.hasNext()) {
      Observer obs= it.next();
      obs.update(this); 
    }
  }
  
}

interface Observer {
  public void update(Subject s);
}


class Indicadores extends Subject  {
   private double temp;
   private double pa;
   private double umidade;
   private double ph
   
   public double getTemp() {
     return temp;
   }
   public double getPA() {
     return pa;
   }
  public double getUmidade() {
     return umidade;
   }
  public double getPH() {
     return ph;
   }
  
   public void setTemp(double temp) {
     this.temp = temp;
     notifyObservers(); // notifica os meus observadores
   }
  
}
