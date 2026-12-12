class Node 
{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data=data;
        this.next=null;
        this.prev=null; 
    }
}
public class doublylinkedlist 
{
    Node head=null;
    void insertbeginning(int data)
    {
        Node newnode= new Node(data);
        newnode.next=head;
        if(head !=null)
        {
          head.prev=newnode;
        }
        head=newnode;
    }
    void insertlast(int data)
    {

        
        if(head==null)
        {
            insertbeginning(data);
            return;
            
        }
        Node temp=head;
        Node newnode=new Node(data);
        while(temp.next !=null)
        {
            temp=temp.next;
        }
        newnode.prev=temp;
        temp.next=newnode;

        
    }
    void insertindex(int index,int data)
    {
        if(index == 0)
        {
            insertbeginning(data);
            return;
        }
        if(index < 0)
        {
            System.out.println("Invalid Index");
            return;
            
        }
        Node temp=head;
        for(int i=0; i<index-1 && temp != null;i++)
        {
            temp=temp.next;
        }
        if(temp==null)
        {
            System.out.println("Index out of bound");
            return;
        }

        Node newnode= new Node(data);
        newnode.next=temp.next;
        newnode.prev=temp;
        if(temp.next!=null)
        {
             temp.next.prev=newnode;

        }
        temp.next=newnode;
    }
    void delete(int data)
    {
        Node temp=head;
        if(head==null)
        {
            System.out.println("List Is Empty");
            return;
        }
        if(head.data==data)
        {
            head=head.next;
            if(head !=null)
            {
                head.prev=null;
            }
            return;

        }
        
        while(temp.next!=null && temp.next.data!=data)
        {
            temp=temp.next;
        }    
        if(temp.next==null)
        {
            System.out.println("Element not found");
            return;
        }
        if (temp.next.next != null) 
        {
            temp.next.next.prev = temp;
        }
        temp.next = temp.next.next;
        
    }
    void deleteindex(int index)
    {
        if(head==null)
        {
        
            System.out.println("List is empty");
            return;
        }
        if(index <0)
        {
            System.out.println("Index out of bound error");
            return;
        }
        if(index==0)
        {
            head=head.next;
            if(head !=null)
            {
                head.prev=null;
            }
            return;
        }
        Node temp=head;
        for(int i=0;i <index -1 && temp!=null;i++)
        {
            temp=temp.next;
        }
        if(temp==null || temp.next==null)
        {
            System.out.println("Index out of bounds");
            return;
        }
        if(temp.next.next != null)
        {
            temp.next.next.prev=temp;
            
        }
        temp.next=temp.next.next;

    }    
    void display()
    {
        Node temp=head;
        while(temp != null )
        {
            System.out.print(temp.data + ">");
            temp=temp.next;
        }
        System.out.println("null");
    }
    void search(int data)
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        Node temp=head;

        while(temp!=null)
        {
            if(temp.data==data)
            {
                System.out.println(true);
                return;
            }
            temp=temp.next;
        }
        System.out.println(false);
    }
    public static void main(String[] args)
    {
        doublylinkedlist list=new doublylinkedlist();
        list.insertbeginning(1);
        list.insertbeginning(3);
        list.insertbeginning(4);
        list.insertbeginning(2);
        list.insertlast(16);
        list.insertlast(20);
        list.insertindex(2,12);
        list.delete(3);
        list.deleteindex(3);
        list.display();
        list.search(4);
    }
}