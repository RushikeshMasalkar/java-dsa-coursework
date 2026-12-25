import java.util.Stack;

public class stockSpan {

    public static void stocksSpan(int[] stocks, int[] span) {

        Stack<Integer> s = new Stack<>();

        span[0] = 1;   //always 1 for first element
        s.push(0);     //stack stores idx

        for (int i = 1; i < stocks.length; i++) {
            int currPrice = stocks[i];
            while (!s.isEmpty() && currPrice > stocks[s.peek()] ) {
                s.pop();
            }
            if(s.isEmpty()){ //last element(greatest)
                span[i] = i + 1;
            }
            else {
                int prevHighIdx = s.peek();
                span[i] = i - prevHighIdx;
            }
            s.push(i);
        }
    }

    public static void main(String[] args) {
        
        int[] stocks = {100, 80, 60, 70, 60, 85, 100};
        int[] span = new int[stocks.length];

        stocksSpan(stocks, span);

        for(int i=0; i<span.length; i++) {
            System.out.println(span[i]);
        }
        System.out.println();
    }
}
