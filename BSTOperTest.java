public class BSTOperTest {
    public static void main(String[] args){
        System.out.println("------BST Operations tester-------");
        DSABinarySearchTree tree=new DSABinarySearchTree();
        tree.insert("5", 5);
        tree.insert("6",6);
        tree.insert("7",7);
        tree.insert("8",8);
        tree.insert("9",9);
        //max test
        tree.Max();
        //min test
        tree.Min();
        //Height test
        tree.Height();
        //balance percentage of tree test
        System.out.println("The balance percentage of tree is "+tree.balance());
        //
        tree.preorder().peekLast();

    }
    
   
    
}
