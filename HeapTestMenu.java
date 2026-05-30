import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class HeapTestMenu
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter heap size: ");
        int size = sc.nextInt();

        DSAHeap heap = new DSAHeap(size);

        int choice;

        do
        {
            System.out.println("\n===== HEAP MENU =====");
            System.out.println("1. Load from CSV");
            System.out.println("2. Add element");
            System.out.println("3. Remove root");
            System.out.println("4. Display heap");
            System.out.println("5. Heapify");
            System.out.println("6. Heap Sort");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                // =========================
                // LOAD FILE
                // =========================
                case 1:
                    loadFromFile(heap);
                    break;

                // =========================
                // ADD
                // =========================
                case 2:
                    System.out.print("Enter priority: ");
                    int p = sc.nextInt();

                    System.out.print("Enter value: ");
                    String v = sc.next();

                    heap.add(p, v);
                    System.out.println("Added!");
                    break;

                // =========================
                // REMOVE
                // =========================
                case 3:
                    try
                    {
                        System.out.println("Removed: " + heap.remove());
                    }
                    catch(Exception e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;

                // =========================
                // DISPLAY
                // =========================
                case 4:
                    heap.display();
                    break;

                // =========================
                // HEAPIFY
                // =========================
                case 5:
                    heap.heapify();
                    System.out.println("Heapified!");
                    break;

                // =========================
                // HEAPSORT
                // =========================
                case 6:
                    heap.heapSort();
                    System.out.println("Sorted!");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 7);

        sc.close();
    }

    // ==========================================
    // FILE LOADER
    // ==========================================
    public static void loadFromFile(DSAHeap heap)
    {
        try
        {
            File file = new File("RandomNames7000.csv");
            Scanner fileScanner = new Scanner(file);

            int count = 0;

            while(fileScanner.hasNextLine())
            {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if(parts.length == 2)
                {
                    int priority = Integer.parseInt(parts[0].trim());
                    String value = parts[1].trim();

                    heap.add(priority, value);
                    count++;
                }
            }

            fileScanner.close();

            System.out.println(count + " records loaded into heap!");
        }
        catch(FileNotFoundException e)
        {
            System.out.println("File not found: RandomNames7000.csv");
        }
        catch(Exception e)
        {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
