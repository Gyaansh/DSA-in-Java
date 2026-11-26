import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class ReverseKelements {
    static void reverse(Deque<Integer> q, int k){
        Stack<Integer> s = new Stack<>();
        int size = q.size();
        for (int i = 0; i < size; i++) {
            if(i < size-k){
                q.addFirst(q.removeLast());
            }else{
                int a = q.removeLast();
                s.push(a);
            }
        }
        
        while(!s.isEmpty()){
            q.addFirst(s.pop());
        }
    }
    public static void main(String[] args) {
        Deque<Integer> q = new LinkedList<>();
        for (int i = 10; i < 101; i+=10) {
            q.addLast(i);
        }
        reverse(q,9);
        int n = q.size();
        for (int i = 0; i < n; i++) {
            System.out.print(q.removeFirst() + ", ");
        }
    }
}
