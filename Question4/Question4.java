class Product {
    protected String title;
    protected int releaseYear;
    protected double price;
    
    public Product(String title, int releaseYear, double price) {
        if (title.length() >= 255) throw new IllegalArgumentException("Title too long!");
        if (releaseYear <= 1800 || releaseYear >= 2026) throw new IllegalArgumentException("Invalid year!");
        
        this.title = title;
        this.releaseYear = releaseYear;
        this.price = price;
    }
    
    public void getDescription() {
        System.out.println("Title: " + title);
        System.out.println("releaseYear: " + releaseYear);
        System.out.println("Price: " + (int)price);
    }
}

class DVD extends Product {
    private double runTime;
    
    public DVD(String title, int releaseYear, double price, double runTime) {
        super(title, releaseYear, price);
        if (runTime >= 720) throw new IllegalArgumentException("Runtime too long!");
        this.runTime = runTime;
    }
    
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + runTime + " minutes");
    }
}

class Magazine extends Product {
    private String author;
    private int numPages;
    
    public Magazine(String title, int releaseYear, double price, String author, int numPages) {
        super(title, releaseYear, price);
        if (author.length() >= 50) throw new IllegalArgumentException("Author name too long!");

        this.author = author;
        this.numPages = numPages;
    }
    
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numPages);
    }

}

class Vinyl extends Product {
    private int size;
    
    public Vinyl(String title, int releaseYear, double price, int size) {
        super(title, releaseYear, price);
       if(size > 12) throw new IllegalArgumentException("Vinyl size too large!");
        this.size = size;
    }
    
    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + size);
    }
}

public class Question4 {
    public static void main(String[] args) {
        try {
            DVD dvd = new DVD("Baby be Mine", 1982, 50000, 4);
            Magazine magazine = new Magazine("Nintendo Power #82", 1997, 25000, "Nintendo", 36);
            Vinyl vinyl = new Vinyl("Song of The Wind", 1967, 350000, 12);
            
            dvd.getDescription();
            System.out.println();
            
            magazine.getDescription();
            System.out.println();
            
            vinyl.getDescription();
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } 
     }
}
