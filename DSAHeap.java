public class DSAHeap
{
    int count;
    int[] priorities;
    Object[] values;

    public DSAHeap(int maxsize)
    {
        priorities = new int[maxsize];
        values = new Object[maxsize];
        count = 0;
    }

    // =========================
    // ADD
    // =========================
    public void add(int priority, Object value)
    {
        if(count >= priorities.length)
        {
            throw new IllegalArgumentException("Heap is full");
        }

        priorities[count] = priority;
        values[count] = value;

        trickleUp(count);

        count++;
    }

    // =========================
    // TRICKLE UP
    // =========================
    private void trickleUp(int curIdx)
    {
        int parentIdx = (curIdx - 1) / 2;

        if(curIdx > 0)
        {
            if(priorities[curIdx] > priorities[parentIdx])
            {
                swap(curIdx, parentIdx);
                trickleUp(parentIdx);
            }
        }
    }

    // =========================
    // REMOVE ROOT
    // =========================
    public Object remove()
    {
        if(count == 0)
        {
            throw new IllegalArgumentException("Heap is empty");
        }

        Object rootValue = values[0];

        priorities[0] = priorities[count - 1];
        values[0] = values[count - 1];

        count--;

        trickleDown(0, count);

        return rootValue;
    }

    // =========================
    // TRICKLE DOWN
    // =========================
    private void trickleDown(int curIdx, int numItems)
    {
        int lChildIdx = curIdx * 2 + 1;
        int rChildIdx = lChildIdx + 1;
        int largeIdx;

        if(lChildIdx < numItems)
        {
            largeIdx = lChildIdx;

            if(rChildIdx < numItems)
            {
                if(priorities[rChildIdx] > priorities[lChildIdx])
                {
                    largeIdx = rChildIdx;
                }
            }

            if(priorities[largeIdx] > priorities[curIdx])
            {
                swap(curIdx, largeIdx);
                trickleDown(largeIdx, numItems);
            }
        }
    }

    // =========================
    // SWAP (keeps arrays aligned)
    // =========================
    private void swap(int i, int j)
    {
        int tempP = priorities[i];
        priorities[i] = priorities[j];
        priorities[j] = tempP;

        Object tempV = values[i];
        values[i] = values[j];
        values[j] = tempV;
    }

    // =========================
    // HEAPIFY
    // =========================
    public void heapify()
    {
        for(int i = (count / 2) - 1; i >= 0; i--)
        {
            trickleDown(i, count);
        }
    }

    // =========================
    // HEAPSORT
    // =========================
    public void heapSort()
    {
        int originalCount = count;

        heapify();

        for(int i = count - 1; i > 0; i--)
        {
            swap(0, i);
            trickleDown(0, i);
        }

        count = originalCount;
    }
     public void display()
    {
        for(int i = 0; i < count; i++)
        {
            System.out.println(priorities[i] + " : " + values[i]);
        }
    }


}