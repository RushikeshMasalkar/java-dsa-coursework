import java.util.*;
public class stackuJCF {

    public static void print(Stack<Integer> s) {
        for(int i = s.size()-1; i >= 0; i--) {
            System.out.println(s.get(i));
        }
    }

    public static void pushAtBottem(Stack<Integer> s, int val) {
        if(s.isEmpty()){
            s.push(val);
            return;
        }
        int top = s.peek();
        s.pop();
        pushAtBottem(s, val);
        s.push(top);
    }
    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();
        for(int i=0; i<str.length(); i++) {
            s.push(str.charAt(i));
        }
        StringBuilder sb = new StringBuilder();
        while(!s.isEmpty()) {
            sb.append(s.pop());
        }
        return sb.toString();

    }
    public static void reverseStack(Stack<Integer> s) {
        if(s.isEmpty()) {
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottem(s, top);

    }
    public static void main(String[] args) {

        //Stack s = new Stack();
        Stack<Integer> s = new Stack<>(); //using JCF
        s.push(1);      
        s.push(2);                        //s.push(data)
        s.push(3);
        s.push(4);
        System.out.println("original stack :");
        print(s);
        System.out.println("after reverse");
        reverseStack(s);
        print(s);
        
        
    }
}




