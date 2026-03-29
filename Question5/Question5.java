import java.util.*;

class Book {
    String title;
    String author;
    int yearOfPublication;
    
    public Book(String title, String author, int yearOfPublication) {
        if(title.length() >= 255) throw new IllegalArgumentException("Title too long!");
        if(author.length() >= 50) throw new IllegalArgumentException("Author name too long!");
        if(yearOfPublication <= 1800 || yearOfPublication >= 2026) throw new IllegalArgumentException("Invalid year!");
        this.title = title;
        this.author = author;
        this.yearOfPublication = yearOfPublication;
    }
    
    public void getInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year of Publication: " + yearOfPublication);
    }
}

class GeneralBooks extends Book {
    String genre;
    
    public GeneralBooks(String title, String author, int yearOfPublication, String genre) {
        super(title, author, yearOfPublication);
        if(genre.length() > 30) throw new IllegalArgumentException("Genre too long!");
        this.genre = genre;
    }
    
    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Genre: " + genre);
    }
}

class ChildrenBooks extends Book {
    int minAge;
    boolean hasVisualisation;
    
    public ChildrenBooks(String title, String author, int yearOfPublication, int minAge, boolean hasVisualisation) {
        super(title, author, yearOfPublication);
        if(minAge <= 3 || minAge >= 12) throw new IllegalArgumentException("Invalid minimum age!");
        this.minAge = minAge;
        this.hasVisualisation = hasVisualisation;
    }
    
    @Override
    public void getInfo() {
        super.getInfo();
        System.out.println("Minimum Age: " + minAge);
        System.out.println("Has Visualisation: " + (hasVisualisation ? "Yes" : "No"));
    }
}

public class Question5 {
    static Stack<Book> bookStack = new Stack<>();
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Pre-load 5 buku
        bookStack.push(new Book("Why Black Moves First", "Wesley So", 2025));
        bookStack.push(new GeneralBooks("Inside Black Mesa", "Dr. Isaac Kleiner", 1997, "Documentary"));
        bookStack.push(new ChildrenBooks("Got Science?", "Rachel Dawes", 2015, 5, true));
        bookStack.push(new Book("The Art of War", "Sun Tzu", 1910));
        bookStack.push(new GeneralBooks("Cosmos", "Carl Sagan", 1980, "Science"));
        
        while(true) {
            System.out.println("=== Library of Alexandria ===");
            System.out.println("1. Add a book");
            System.out.println("2. View all books");
            System.out.println("3. Delete Book");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            if(choice == 1) addBook(sc);
            else if(choice == 2) viewBooks();
            else if(choice == 3) deleteBook(sc);
            else if(choice == 4) break;
            else System.out.println("Invalid option, please try again.");
        }
        sc.close();
    }
    
    static void addBook(Scanner sc) {
        System.out.println("1. Book");
        System.out.println("2. General Book");
        System.out.println("3. Children Book");
        System.out.print("Choose book type: ");
        int type = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        System.out.print("Year of Publication: ");
        int year = sc.nextInt();
        sc.nextLine();
        
        try {
            if(type == 1) {
                bookStack.push(new Book(title, author, year));
            } else if(type == 2) {
                System.out.print("Genre: ");
                String genre = sc.nextLine();
                bookStack.push(new GeneralBooks(title, author, year, genre));
            } else if(type == 3) {
                System.out.print("Minimum Age: ");
                int minAge = sc.nextInt();
                sc.nextLine();
                System.out.print("Has Visualisation (true/false): ");
                boolean hasVisualisation = sc.nextBoolean();
                sc.nextLine();
                bookStack.push(new ChildrenBooks(title, author, year, minAge, hasVisualisation));
            } else {
                System.out.println("Invalid book type.");
                return;
            }
            System.out.println("Book added successfully!");
        } catch(IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    static void viewBooks() {
        if(bookStack.isEmpty()) {
            System.out.println("No books in the library.");
            return;
        }
        
        // Pakai temp stack agar urutan benar
        Stack<Book> temp = new Stack<>();
        while(!bookStack.isEmpty()) {
            temp.push(bookStack.pop());
        }
        while(!temp.isEmpty()) {
            Book book = temp.pop();
            book.getInfo();
            System.out.println();
            bookStack.push(book);
        }
    }
    
    static void deleteBook(Scanner sc) {
        if(bookStack.isEmpty()) {
            System.out.println("No books to delete.");
            return;
        }
        System.out.print("Enter title to delete: ");
        String title = sc.nextLine();
        
        Stack<Book> temp = new Stack<>();
        boolean found = false;
        
        while(!bookStack.isEmpty()) {
            Book book = bookStack.pop();
            if(book.title.equals(title) && !found) {
                found = true;
            } else {
                temp.push(book);
            }
        }
        
        while(!temp.isEmpty()) {
            bookStack.push(temp.pop());
        }
        
        if(found) System.out.println("Book deleted!");
        else System.out.println("Book not found!");
    }
}