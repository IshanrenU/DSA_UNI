import java.util.Scanner;

public class TreeMenuApp 
{
    public static void main(String[] args) 
    {
        DSABinarySearchTree tree = new DSABinarySearchTree();
        DSALinkedList ll;
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Binary Search Tree Menu =====");
            System.out.println("1. Add node");
            System.out.println("2. Delete node");
            System.out.println("3. Display tree");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) 
            {
                case 1: // Add node
                    System.out.print("Enter key: ");
                    String key = sc.nextLine();

                    System.out.print("Enter value: ");
                    String value = sc.nextLine();

                    try {
                        tree.insert(key, value);
                        System.out.println("Node inserted.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2: // Delete node
                    System.out.print("Enter key to delete: ");
                    String delKey = sc.nextLine();

                    try {
                        tree.delete(delKey);
                        System.out.println("Node deleted.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3: // Display tree
                    System.out.println("\nChoose traversal:");
                    System.out.println("1. Inorder");
                    System.out.println("2. Preorder");
                    System.out.println("3. Postorder");
                    System.out.print("Enter choice: ");

                    int tChoice = sc.nextInt();
                    sc.nextLine();

                    try {
                        switch (tChoice) 
                        {
                            case 1:
                                System.out.println("Inorder Traversal:");
                                ll=tree.inorder();
                                ll.peekAll();
                                break;

                            case 2:
                                System.out.println("Preorder Traversal:");
                                ll=tree.preorder();
                                ll.peekAll();
                                break;

                            case 3:
                                System.out.println("Postorder Traversal:");
                                ll=tree.postorder();
                                ll.peekAll();

                                break;

                            default:
                                System.out.println("Invalid traversal choice.");
                        }
                    } catch (Exception e) {
                        System.out.println("Tree is empty.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 0);

        sc.close();
    }
}