import java.util.NoSuchElementException;



public class DSABinarySearchTree {

    private class DSATreeNode {
        private String m_key;
        private Object m_value;
        private DSATreeNode m_leftChild;
        private DSATreeNode m_rightChild;

        public DSATreeNode(String inKey, Object inVal) {
            if (inKey == null)
                throw new IllegalArgumentException("Key cannot be null");

            m_key = inKey;
            m_value = inVal;
            m_rightChild = null;
            m_leftChild = null;
        }

        public String getKey() { return m_key; }
        public Object getValue() { return m_value; }

        public DSATreeNode getLeft() { return m_leftChild; }
        public void setLeft(DSATreeNode newLeft) { m_leftChild = newLeft; }

        public DSATreeNode getRight() { return m_rightChild; }
        public void setRight(DSATreeNode newRight) { m_rightChild = newRight; }
    }

    private DSATreeNode m_root;

    public DSABinarySearchTree() {
        m_root = null;
    }

    // 🔹 FIND WRAPPER
    public Object find(String key) {
        return recFind(key, m_root);
    }

    // 🔹 RECURSIVE FIND
    private Object recFind(String key, DSATreeNode currNode) {
        Object value = null;

        if (currNode == null)
            throw new NoSuchElementException("Key " + key + " not found");

        else if (key.equals(currNode.getKey()))
            value = currNode.getValue();

        else if (key.compareTo(currNode.getKey()) < 0)
            value = recFind(key, currNode.getLeft());

        else
            value = recFind(key, currNode.getRight());

        return value;
    }

    // 🔹 INSERT WRAPPER
    public void insert(String key, Object value) {
        m_root = insertRec(m_root, key, value);
    }

    // 🔹 RECURSIVE INSERT
    private DSATreeNode insertRec(DSATreeNode current, String key, Object value) {
        DSATreeNode updateNode = current;

        if (updateNode == null) {
            updateNode = new DSATreeNode(key, value);
        }
        else if (key.equals(updateNode.getKey())) {
            throw new IllegalArgumentException("Duplicate key");
        }
        else if (key.compareTo(updateNode.getKey()) > 0) {
            updateNode.setRight(insertRec(updateNode.getRight(), key, value));
        }
        else {
            updateNode.setLeft(insertRec(updateNode.getLeft(), key, value));
        }

        return updateNode;
    }
    //Min
    public void Min(){
        System.out.println("The value of minimumn key is "+ MinRec(m_root));
    }
    private String MinRec(DSATreeNode currNode){
        String min;
        if(currNode.getLeft()!=null){
            min=MinRec(currNode.getLeft());
        
        }
        else{
            min=currNode.getKey();
        }
        return min;

    }
    //Max
    public void Max(){
        System.out.println("The value of maximun key is "+MaxRec(m_root));
    }
    private String MaxRec(DSATreeNode currNode){
        String max;
        if(currNode.getRight()!=null){
            max=MaxRec(currNode.getRight());


        }
        else{
            max=currNode.getKey();
        }
        return max;
    }
    //Height
    public  void Height(){
        System.out.println("Height of the tree is "+HeightRec(m_root));

        
    }
    private int HeightRec(DSATreeNode currNode){
        int currHeight,iLeft,iRight;
        if(currNode==null){
            currHeight=-1;
        }
        else {
            iLeft=HeightRec(currNode.getLeft());
            iRight=HeightRec(currNode.getRight());
            if(iLeft>iRight){
                currHeight=iLeft+1;
            }
            else{
                currHeight=iRight+1;
            }
           
        }
         return currHeight;
        
    }
    public double balance(){
        if(m_root==null){
            return 100.0;
        }
        int LeftHeight=HeightRec(m_root.getLeft())+1;
        int RightHeight=HeightRec(m_root.getRight())+1;
        return balanceRec(LeftHeight, RightHeight);
    }
    private double balanceRec(int LeftHeight,int RightHeight){
        int max=Math.max(LeftHeight,RightHeight);
        int min=Math.min(LeftHeight,RightHeight);
        if(max==0){
            return 100.0;
        }
        return ((double)min/max)*100;

    }
    public DSALinkedList inorder(){
        DSALinkedList list=new DSALinkedList();
        inorderRec(m_root,list);
        return list;    }
    private void inorderRec(DSATreeNode root,DSALinkedList list){
        if(root!=null){
            inorderRec(root.getLeft(), list);
            list.insertLast(root.getKey());
            inorderRec(root.getRight(), list);
        }
    }
    public DSALinkedList preorder(){
        DSALinkedList list=new DSALinkedList();
        preorderRec(m_root,list);
        return list;    }
    private void preorderRec(DSATreeNode root,DSALinkedList list){
        if(root!=null){
            list.insertLast(root.getKey());
            preorderRec(root.getLeft(), list);
            preorderRec(root.getRight(), list);
        }
    }
    public DSALinkedList postorder(){
        DSALinkedList list=new DSALinkedList();
        postorderRec(m_root,list);
        return list;    }
    private void postorderRec(DSATreeNode root,DSALinkedList list){
        if(root!=null){
            postorderRec(root.getLeft(), list);
            postorderRec(root.getRight(), list);
            list.insertLast(root.getKey());
        }
    }
    //delete node
    public void delete(String key){
        m_root=deleteRec(key,m_root);
    }
    private  DSATreeNode deleteRec(String key,DSATreeNode curNode){
        DSATreeNode updateNode;
        if(curNode==null){
            throw new NoSuchElementException("Key" + key+"not found ");
        }
        else if(key.equals(curNode.getKey())){
            updateNode=deleteNode(curNode);
        }
        else if(key.compareTo(curNode.getKey())<0){
            curNode.setLeft(deleteRec(key, curNode.getLeft()));
            updateNode=curNode;
        }
        else {
            curNode.setRight(deleteRec(key,curNode.getRight()));
            updateNode=curNode;
        }
        return updateNode;

    } 
    private DSATreeNode deleteNode(DSATreeNode delNode){
        DSATreeNode updateNode;
        //case 1: no children
        if(delNode.getLeft()==null && delNode.getRight()==null){
            updateNode=null;
        }
        //case 2: one child(left)
        else if(delNode.getLeft()!=null && delNode.getRight()==null){
            updateNode=delNode.getLeft();
        }
        //case 2:one child(right)
        else if(delNode.getLeft()==null && delNode.getRight()!=null){
            updateNode=delNode.getRight();
        }
        //case 3:two children
        else{
            updateNode=promoteSuccessor(delNode.getRight());
            //fix right subtree if needed
            if(updateNode!=delNode.getRight()){
                updateNode.setRight(delNode.getRight());
            }
            //attach left subtree
            updateNode.setLeft(delNode.getLeft());

        }
        return updateNode;
    }
    private DSATreeNode promoteSuccessor(DSATreeNode curNode)
{
    DSATreeNode successor;

    // Base case: leftmost node
    if (curNode.getLeft() == null)
    {
        successor = curNode;
    }
    else
    {
        successor = promoteSuccessor(curNode.getLeft());

        // Reconnect subtree
        if (successor == curNode.getLeft())
        {
            curNode.setLeft(successor.getRight());
        }
    }

    return successor;
}

    
}


