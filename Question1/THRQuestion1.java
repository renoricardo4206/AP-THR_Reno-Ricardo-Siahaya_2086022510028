import java.util.*;
//Referensi solusi dari Hanz
// Solusi: Pop berpasangan (bulan & nama), simpan di array berdasarkan index bulan, lalu push kembali ke stack untuk output
class Solution {
    public String[] solving(Stack<String> input) {
        
        // Urutan bulan sebagai "index sorting"
        String[] months = { "january", "february", "march", "april", "may", "june",
                            "july", "august", "september", "october", "november", "december" };
        
        String[] tempName  = new String[12];
        String[] tempMonth = new String[12];
        
        // Pop berpasangan: bulan dulu, lalu nama
        while (!input.isEmpty()) {
            String month = input.pop();
            String name  = input.pop();
            
            // Cari index bulan, simpan nama & bulan di index yang sama
            for (int i = 0; i < months.length; i++) {
                if (month.toLowerCase().equals(months[i])) {
                    tempMonth[i] = month;
                    tempName[i]  = name;
                    break;
                }
            }
        }
        
        // Push ke stack dari index 11→0 (agar saat pop urutannya 0→11)
        Stack<String> resultStack = new Stack<>();
        for (int i = 11; i >= 0; i--) {
            if (tempName[i] != null) {
                resultStack.push(tempMonth[i]);
                resultStack.push(tempName[i]);
            }
        }
        
        // Pop stack ke array
        String[] result = new String[resultStack.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = resultStack.pop();
        }
        
        return result;
    }
}

public class THRQuestion1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Baca input, split, push ke stack
        String[] split = sc.nextLine().split(" ");
        Stack<String> stack = new Stack<>();
        for (String s : split) {
            stack.push(s);
        }
        
        // Solve & print
        Solution sol = new Solution();
        System.out.println(Arrays.toString(sol.solving(stack)));
        
        sc.close();
    }
}