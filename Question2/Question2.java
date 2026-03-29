import java.util.*;
abstract class Stand {
    
    public Stack<String> expose(Queue<String> input) {
        Stack<String> stack = new Stack<>();
        while (!input.isEmpty()) {
            String name = input.poll();
            if (condition(name)){
                stack.push(name);
            }
        }
        return stack;
    }

    public abstract boolean condition(String name);
}


class Josuke extends Stand {
    @Override
    public boolean condition(String name) {
        return name.charAt(0) == 'K';
    }
}


class Jotaro extends Stand {
    @Override
    public boolean condition(String name) {
        return name.length() <= 3;
    }
}


class Okuyasu extends Stand {
    @Override
    public boolean condition(String name) {
        String lower = name.toLowerCase();
        for (int i = 0; i < lower.length() - 1; i++) {
    if (lower.charAt(i) == lower.charAt(i+1)) {
        return true;
         }
     }
    return false;
    }
}


class Koichi extends Stand {
    @Override
    public boolean condition(String name) {
        int count = 0;
        String lower = name.toLowerCase();
        for(int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if(c == 'a' || c == 'i' || c == 'u' || c == 'e' || c == 'o') {
                count++;
            }
        }
        return count >= 3;
    }
}


class Rohan extends Stand {
    @Override
    public boolean condition(String name) {
        String reversed = new StringBuilder(name).reverse().toString();
        return name.equalsIgnoreCase(reversed);
    }
}


public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Baris 1: nama karakter
        String character = sc.nextLine();
        
        // Baris 2: nama-nama dimasukkan ke Queue
        String[] inputArr = sc.nextLine().split(" ");
        Queue<String> inputQueue = new LinkedList<>(Arrays.asList(inputArr));
        
        // Pilih subclass berdasarkan karakter
        Stand stand = null;
        if (character.equals("Josuke")) stand = new Josuke();
        else if (character.equals("Jotaro")) stand = new Jotaro();
        else if (character.equals("Okuyasu")) stand = new Okuyasu();
        else if (character.equals("Koichi")) stand = new Koichi();
        else if (character.equals("Rohan")) stand = new Rohan();
        
        // Expose
        Stack<String> result = stand.expose(inputQueue);
        
        // Print output
        if (result.isEmpty()) {
            System.out.println(character + " exposed no one.");
        } else {
            System.out.println(character + " exposed someone!");
        }
        String[] arrested = result.toArray(new String[0]);
        System.out.println("Arrested: " + Arrays.toString(arrested));      
        sc.close();
    }
}