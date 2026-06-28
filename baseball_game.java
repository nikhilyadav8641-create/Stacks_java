class node
{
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
    void push(int ele)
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
    }
    void display()
    {
        node temp=head;
        if(head==null)
        {
            System.out.println("Stack is empty.\n");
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
    }
    int peek()
    {
        if(head==null)
        {
            System.out.println("Stack is empty.\n");
            return -1;
        }
        return head.val;
    }
    void pop()
    {
        if(head==null)
        {
            System.out.println("stack is empty.\n");
            return;
        }
        else
        {
            node x=head;
            System.out.println("Popped value " + x.val);
            head=head.next;
        }
    }
}
public class baseball_game {
    public static void main(String[] args) {
        Mystack st = new Mystack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.pop();
    }
}
