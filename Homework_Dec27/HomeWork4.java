abstract class Currency {
    String description = "A Currency";
    
    public String getCurrencyDescription() {
        return description;
    }
    
    public abstract double cost(double c);
}

class Rupee extends Currency {
    double value;
    
    public Rupee() {
        description = "Indian Rupee";
        value = 85.0; 
    }

    @Override
    public double cost(double c) {
        return c * value;
    }
}

class Dollar extends Currency {
    double value;
    
    public Dollar() {
        description = "USD Dollar";
        value = 1.0;
    }

    @Override
    public double cost(double c) {
        return c * value;
    }
}

abstract class Decorator extends Currency {
    public abstract String getDescription();
}

class USDDecorator extends Decorator {
    Currency currency; 

    public USDDecorator(Currency currency) {
        this.currency = currency;
    }

    @Override
    public String getDescription() {
        return currency.getCurrencyDescription() + ", is the US's main Currency";
    }

    @Override
    public double cost(double c) {
        return currency.cost(c);
    }
}

public class HomeWork4 {
    public static void main(String[] args) {
        Currency rupee = new Rupee();
        Currency dollar = new Dollar();
        
        Currency usdDecorated = new USDDecorator(dollar);

        System.out.println(rupee.getCurrencyDescription());
        System.out.println(dollar.getCurrencyDescription());
        
        System.out.println("With decorator:");
    
        System.out.println(((USDDecorator)usdDecorated).getDescription());
    }
}