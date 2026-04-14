
package javaapplication43;
public class Doubly {
    Node head;
    
    void insert(int data)
    {
        Node newnode = new Node(data);
        
        if(head == null)
        {
            head = newnode;
        }
        else
        {
            Node temp = head;
            while(temp.next != null)
            {
                temp = temp.next;
            }
            temp.next = newnode;
            newnode.prev = temp;
        }
    }
    
    void insertAtPosition(int data, int pos)
    {
        Node newnode = new Node(data);
        
        if(pos == 1)
        {
            newnode.next = head;
            if(head != null)
            {
                head.prev = newnode;
            }
            head = newnode;
            return;
        }
        
        Node temp = head;
        
        for(int i = 1; i < pos - 1; i++)
        {
            if(temp == null)
            {
                System.out.println("Invalid Position");
                return;
            }
            temp = temp.next;
        }
        
        newnode.next = temp.next;
        newnode.prev = temp;
        
        if(temp.next != null)
        {
            temp.next.prev = newnode;
        }
        
        temp.next = newnode;
    }
    
    void display()
    {
        Node temp = head;
        
        while(temp != null)
        {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.print("NULL");
    }
}
