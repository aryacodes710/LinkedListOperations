class Node 
{
    int data;
    Node next;

    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
    public class LinkedList
    {
        Node head=null;
        void insertbegining(int data)
        {
            Node newnode=new Node(data);
            newnode.next=head;
            head=newnode;

        }
        void insertlast(int data)
        {
            if(head == null)
            {
                insertbegining(data);
                return;
            }
            Node newnode=new Node(data);
            Node temp=head;
        while (temp.next != null) 
        {
              temp=temp.next;
        }
        
        temp.next=newnode;
    }
        void insertindex(int index,int value)
        {
            if(index < 0)
            {
                System.out.println("Invalid index ");
                return;
            }
            if(index == 0)
            {
                insertbegining(value);
                return;
            }
            Node temp=head;
            for(int i=0;i< index-1 && temp !=null;i++)
            {
                temp=temp.next;
            }
            if (temp == null) {
            System.out.println("Index out of bounds");
            return;
            }
            Node newnode=new Node(value);
            newnode.next=temp.next;
            temp.next=newnode;
        }
         void delete(int data)
        {
            if(head==null)
            {
                System.out.println("List is Empty");
                return;
            }
            Node temp=head;
            if(head.data==data)
            {
                head=head.next;
                return;
            }
            while(temp.next!=null && temp.next.data != data)
            {
                temp=temp.next;

            }
            if(temp.next==null)
            {
                System.out.println("Element not found");
                return;
            }
            temp.next=temp.next.next;
        }
        void deleteIndex(int index)
        {
            if(head == null)
            {
                System.out.println("List is empty");
                return;
            }
            if(index < 0)
            {
                System.out.println("Invalid index ");
                return;
            }
            if(index ==0 )
            {
                head=head.next;
                return;
            }
            Node temp=head;
            for(int i=0;i< index-1 &&  temp !=null;i++)
            {
                temp=temp.next;
            }
            if(temp == null || temp.next == null)
            {
                System.out.println("INDEX OUT OF BOUNDS");
                return;

            }

            temp.next=temp.next.next;

        }
        void search(int data)
        {
            Node temp=head;
            while(temp !=null)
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
            


            
        
        void display()
        {
            Node temp=head;
            while(temp!=null)
            {
                System.out.print(temp.data+">");
                temp=temp.next;
            }
            System.out.println("null");
        }
    public static void main(String[] args)
    {
        LinkedList list= new LinkedList();
        list.insertbegining(1);
        list.insertbegining(2);
        list.insertbegining(3);
        list.insertlast(6);
        list.insertlast(8);
        list.insertbegining(5);
        list.insertindex(5,10);
        list.deleteIndex(1);
        list.display();
        list.search(1);
        
       }
   } 
    

