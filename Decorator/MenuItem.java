package Decorator;

interface MenuItem{
    String getName();
    double getPrice();
}

class Burger implements MenuItem{
    public String getName(){return "Burger";}
    public double getPrice(){return 5.0;}
}

class Fries implements MenuItem{
    public String getName(){return "Fries";}
    public double getPrice(){return 2.5;}
}

class Hotdog implements MenuItem{
    public String getName(){return "Hotdog";}
    public double getPrice(){return 3.0;}
}

