import java.util.Stack;
public class pushatbottom_recursion {
    public static void poushAtbottom(Stack <Integer> st, int ele){
            if(st.size()==0)
            {
                st.push(ele);
                return;
            }
            int top=st.pop();
            poushAtbottom(st, ele);
            st.push((top));

    }
    public static void main(String[] args) {
        Stack <Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        int ele=50;
        poushAtbottom(st,ele);
        System.out.println(st);
    }
}
