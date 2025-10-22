package Decorator;

abstract class ToppingDecorator implements MenuItem{
    protected MenuItem menuItem;
    public ToppingDecorator(MenuItem menuItem){
        this.menuItem = menuItem;
    }
}

class Ketchup extends ToppingDecorator{
    public Ketchup(MenuItem menuItem){super(menuItem);}
    public String getName(){return menuItem.getName() + ", Ketchup";}
    public double getPrice(){return menuItem.getPrice() + 0.2;}
}

class Cheese extends ToppingDecorator{
    public Cheese(MenuItem menuItem){super(menuItem);}
    public String getName(){return menuItem.getName() + ", Cheese";}
    public double getPrice(){return menuItem.getPrice() + 0.5;}
}

class Onions extends ToppingDecorator{
    public Onions(MenuItem menuItem){super(menuItem);}
    public String getName(){return menuItem.getName() + ", Onions";}
    public double getPrice(){return menuItem.getPrice() + 0.3;}
}

class Lettuce extends ToppingDecorator{
    public Lettuce(MenuItem menuItem){super(menuItem);}
    public String getName(){return menuItem.getName() + ", Lettuce";}
    public double getPrice(){return menuItem.getPrice() + 0.4;}
}

class Mustard extends ToppingDecorator{
    public Mustard(MenuItem menuItem){super(menuItem);}
    public String getName(){return menuItem.getName() + ", Mustard";}
    public double getPrice(){return menuItem.getPrice() + 0.2;}
}