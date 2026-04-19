import java.util.*;

public class DSALinkedList
{
    private class DSALinkNode
    {
        Object value;
        DSALinkNode next;
        DSALinkNode prev;
        


        DSALinkNode(Object inValue)
        {
            value = inValue;
            next = null;
            prev = null;
        }

        Object getValue() 
        {
            return value;
        }

        void setValue(Object inValue)
        {
            value = inValue;
        }

        DSALinkNode getNext()
        {
            return next;
        }

        void setNext(DSALinkNode newNext)
        {
            next = newNext;
        }

        DSALinkNode getPrev()
        {
            return prev;
        }

        void setPrev(DSALinkNode newPrev)
        {
            prev = newPrev;
        }



    }

    public boolean isEmpty()
    {
        return head == null;
    }


    private DSALinkNode head;
    private DSALinkNode tail;
    

    DSALinkedList()
    {
        head = null;
        tail = null;
        
    }

    public void insertFirst(Object newValue)
    {
        DSALinkNode newNode = new DSALinkNode(newValue);
        if  (isEmpty())
        {
            head = newNode;
            tail = newNode;
            
        }
        else
        {
            newNode.setNext(head);  
            head.setPrev(newNode);
            head = newNode;
        }
    }

    public void insertLast(Object newValue)
    {
        DSALinkNode newNode = new DSALinkNode(newValue);
        if(isEmpty())
        {
            head = newNode;
            tail = newNode;
           
        }
        else
        {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
          
            
            
        }
    }

    public Object peekFirst()
    {
        Object nodeValue;

        if(isEmpty())
        {
            throw new NoSuchElementException("The linked List is Empty");
            
        }
        else
        {
            nodeValue = head.getValue();
            return nodeValue;
        }
    }

    public Object peekLast()
    {
        Object nodeValue;
        if(isEmpty())
        {
            throw new NoSuchElementException("The linked List is Empty");
        }
        else
        {
            nodeValue = tail.getValue();
            return nodeValue;
        }
    }

    public Object removeFirst()
    {
        Object nodeValue;

        if(isEmpty())
        {
            throw new NoSuchElementException("The linked List is Empty");
           
        }
        else if( head == tail)
        {
            nodeValue = head.getValue();
            head = null;
            tail = null;

        }

        else
        {
            nodeValue = head.getValue();
            head = head.getNext();
            head.setPrev(null);

            
        }
        return nodeValue;
    }

    public Object removeLast()
    {
        Object nodeValue;

        if(isEmpty())
        {
            throw new NoSuchElementException("The linked List is Empty");
        }
        else if( head == tail )
        {
            nodeValue = head.getValue();
            head = null;
            tail = null;
        }
        else
        {
            nodeValue = tail.getValue();
            tail = tail.getPrev();
            tail.setNext(null);
            
        }
        return nodeValue;
    }

    public void peekAll()
    {
        if(isEmpty())
        {
            throw new NoSuchElementException("The LinkedList is empty");
        }
        peekAllRec(head);
        
    }
    private void peekAllRec(DSALinkNode current)
    {
        if(current != null)
        {
            System.out.println(current.getValue());
            peekAllRec(current.getNext());
        }
    }
}



