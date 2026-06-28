
class node{
    int val;
    node next;
    node(int val)
    {
        this.val=val;
    }
}
class Mystack{
    node head;
    int len;
    int peek()
    {
        if(head==null)
        {
            System.out.println("Stack is empty");
            return -1;
        }
       return head.val;
    }
    int pop()//delete at head
    {
        if(head==null)
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int x=head.val;
        head=head.next;
        len--; 
        return x;
    }
    void push(int ele)//add at head
    {
        node temp=new node(ele);
        if(head==null)
        {
            head=temp;
        }
        else
        {
            temp.next=head;
            head=temp;
        }
        len++;
    }
    void display()
    {
        node temp=head;
        if(head==null)
        {
            return;
        }
        else
        {
            while(temp!=null)
            {
                System.out.print(temp.val + " ");
                temp=temp.next;
            }
        }
        System.out.println();
    }
    int size(){
        return len;
    }
}
public class stack_LL {
    public static void main(String[] args) {
        Mystack st = new Mystack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.display();
        System.out.println(st.peek());
        st.display();
        System.out.println(st.pop());
        st.display();
        st.push(100);
        st.display();
        System.out.println(st.size());
    }
}
