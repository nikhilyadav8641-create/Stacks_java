class node{
    int val;
    node next;
    node(int val)
    {
        this.val=val;
    }
}
class stack_nge{
    node top=null;
    void push(int ele)
    {
        node temp=new node(ele);
        if(top==null)
        {
            top=temp;
        }
        else
        {
            temp.next=top;
            top=temp;
        }
    }
    int peek()
    {
        if(top==null)
        return -1;
        return top.val;
    }
    void pop()
    {
        if(top==null)
        return;
        else
        top=top.next;
    }
    int size()
    {
        if(top==null)
        return 0;
        int c=0;
        node temp=top;
            while(temp!=null)
            {
                c++;
                temp=temp.next;
            }
        return c;
    }
    int[] nge(int [] arr)
    {
        int n=arr.length;
        int [] nge=new int[n];
        nge[n-1]=-1;
        push(arr[n-1]);
        for(int i=n-2;i>=0;i--)
        {
            while(size()>0 && arr[i]>=peek())
            pop();
            if(size()==0)
            nge[i]=-1;
            else
            nge[i]=peek();
            push(arr[i]);
        }
        for(int i=0;i<n;i++)
        {
            arr[i]=nge[i];
        }
        return arr;
    }
}
public class next_greater {
    public static void main(String[] args) {
        int [] arr={11,8,3,5,2,3,6,4};
        stack_nge st=new stack_nge();
        int [] ans=st.nge(arr);
        for (int i=0;i<ans.length;i++)
        {
            System.out.print(ans[i]+" ");
        }
        
    }
}
