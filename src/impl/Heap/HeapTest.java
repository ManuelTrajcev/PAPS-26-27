package impl.Heap;

import java.util.Random;

public class HeapTest {
    
    public static void main(String[] args) {
        int i;
        Random r = new Random(System.currentTimeMillis());
        
        Heap<Integer> heap = new Heap<Integer>(100);
        
        for (i=0;i<100;i++)
            heap.setElement(i, r.nextInt(1000));

        heap.buildHeap();

        for (int j = 0; j < heap.size(); j++) {
            System.out.print(heap.getAt(j) + ", ");
        }
        System.out.println();

        System.out.println("----------");
        heap.heapSort();

        for (int j = 0; j < heap.size(); j++) {
            System.out.print(heap.getAt(j) + ", ");
        }
        
        for (i=1;i<100;i++) {
            if (heap.getAt(i-1).compareTo(heap.getAt(i)) > 0)
                System.out.println("ERROR");
        }
        
    }
    
}
