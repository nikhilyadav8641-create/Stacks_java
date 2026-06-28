class node{
    int val;
    node next;
    node (int val)
    {
        this.val=val;
    }
}
class stack_nge{
    node top;
    void push(int ele)
    {
        node temp=new node(ele);
        if(top==null)
        top=temp;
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
        else{
            top=top.next;
        }
    }
    int size()
    {
        int c=0;
        node temp=top;
        if(top==null)
        return c;
        else
        {
            while(temp!=null)
            {
                c++;
                temp=temp.next;
            }
     
     return c;
       }
    }
    int[] nse(int []arr)
    {
        int n=arr.length;
        int[] nse=new int[n];
        nse[n-1]=-1;
        push(arr[n-1]);
        for(int i=n-2;i>=0;i--)
        {
            while(size()>0 && peek()>=arr[i])
            pop();
            if(size()==0)
            nse[i]=-1;
            else
            nse[i]=peek();
            push(arr[i]);
        }
        return nse;
    }
}
public class next_smaller {
    public static void main(String[] args) {
        int [] arr={11,8,3,5,2,3,6,4};
        stack_nge st=new stack_nge();
        int [] ans=st.nse(arr);
        for (int i=0;i<ans.length;i++)
        {
            System.out.print(ans[i]+" ");
        }
        
    }
}
