public class DSAHeapEntry{
    int priority;
    Object value;

    public DSAHeapEntry(int fpriority,Object fvalue){
        priority=fpriority;
        value=fvalue;

    }
    public DSAHeapEntry(){
        priority=0;
        value=0;

    }

    public int getPriority(){
        return priority;

    }
    public void setPriority(int fpriority){
         priority=fpriority;

    }
    public Object getValue(){
        return value;

    }
    public void setValue(Object fvalue){
        value=fvalue;
    }
    

 
}