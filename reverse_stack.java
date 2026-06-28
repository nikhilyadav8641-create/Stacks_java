import java.util.Stack;

public class reverse_stack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        Stack<Integer> st2=new Stack<>();
        Stack<Integer> st3=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println("Stack before reversing it : ");
        System.out.println(st);
        // while(st.size()!=0)
        // {
        //     st2.push(st.pop());
        // }
        // System.out.println("Stack 2 --> ");
        // System.out.println(st2);
        // while(st2.size()!=0)
        // {
        //     st3.push(st2.pop());
        // }
        // System.out.println("Stack 3 --->");
        // System.out.println(st3);
        // while(st3.size()!=0)
        // {
        //     st.push(st3.pop());
        // }
        // System.out.println("Stack after reversing --> ");
        // System.out.println(st);
        int n=st.size();
        int[] a = new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=st.pop();
        }
        // System.out.println(st);
        for(int i=0;i<n;i++)
        {
            st.push(a[i]);
        }
        System.out.println("Stack after reversing --> ");
        System.out.println(st);
    }
}
