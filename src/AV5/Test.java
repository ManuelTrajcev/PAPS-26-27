package AV5;

import impl.Hash.CBHT;
import impl.Hash.OBHT;

public class Test {
    public static void main(String[] args) {
        OBHT<String, Integer> hashTable = new OBHT<>(2 * 5 - 1);
        hashTable.insert("H", 1);
        hashTable.insert("He", 2);
        hashTable.insert("Li", 3);
        hashTable.insert("Be", 4);
        hashTable.insert("B", 5);
        hashTable.insert("C", 6);
        hashTable.insert("N", 7);

        int searchKey = hashTable.search("G");

        if (searchKey != -1) {
            System.out.println(hashTable.getBucket(searchKey));
        } else {
            System.out.println("None");
        }
    }
}
