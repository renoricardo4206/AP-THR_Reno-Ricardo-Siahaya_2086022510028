class Food{
    int basePrice;
    String name;
    public Food(String name,int basePrice){
        this.basePrice = basePrice;
        this.name = name;
    }
    int calcPrice(){
        return basePrice + 5000;
    }
    void getInfo(){
        System.out.println("Food: " + name);
        System.out.println("Price: " + calcPrice());
        
    }
}

class RegularMenu extends Food{
    public RegularMenu(String name, int basePrice){
        super(name, basePrice);
    }
    @Override
    int calcPrice(){
        return basePrice + 5000 + 10000;
    }
}

class SpecialMenu extends Food{
    public SpecialMenu(String name, int basePrice){
        super(name, basePrice);
    }
    @Override
    int calcPrice(){
        return basePrice + 5000 + 20000;
    }
}

public class Question3 {
    public static void main(String[] args) {
        Food beefRendang = new Food("Beef Rendang", 15000);
        RegularMenu chickenRamen = new RegularMenu("Chicken Ramen", 20000);
        SpecialMenu fieryFriedRice = new SpecialMenu("Fiery Fried Rice", 80000);
        
        beefRendang.getInfo();
        System.out.println();
        
        chickenRamen.getInfo();
        System.out.println();
        
        fieryFriedRice.getInfo();
    }
}