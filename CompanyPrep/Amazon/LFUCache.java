package CompanyPrep.Amazon;
import java.util.HashMap;
public class LFUCache {
    public static void main(String agrs[]){
        LFUCache cache = new LFUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 1
        cache.put(3, 3);                  // evicts 2
        System.out.println(cache.get(2)); // -1
        System.out.println(cache.get(3)); // 3
        cache.put(4, 4);                  // evicts 1
        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 

    }

    private static class Node{
        int key, value, freq;
        Node prev, next;
        Node(int k , int v){
            this.key = k;
            this.value = v;
            freq = 1;
        }
    }
    private static class DLList{
        Node head, tail;
        int size;

        DLList(){
            head = new Node(0, 0);
            tail = new Node(0,0);
            head.next = tail;
            tail.prev= head;
        }

        void addToTail(Node node){
            Node prev = tail.prev;
            prev.next = node;
            node.prev = prev;
            node.next = tail;
            tail.prev = node;
            size++;
        }

        void remove (Node node){
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        Node removeLRU(){
            Node LRU = head.next;
            remove(LRU);
            return LRU;
        }
    }

    private final int capacity;
    private int minFreq;
    private final HashMap<Integer, Node> nodeMap;
    private final HashMap<Integer, DLList> freqMap;

    public LFUCache(int capacity){
        this.capacity = capacity;
        nodeMap = new HashMap<>();
        freqMap = new HashMap<>();
    }

    public int get(int key){
        Node node = nodeMap.get(key);
        if(node == null){return -1;}
        bump(node);
        return node.value;
    }

    public void put(int key , int value){
        if(capacity == 0){return ;}
        Node node = nodeMap.get(key);
        if(node != null){
            node.value = value;
            bump(node);
            return;
        }
        if(nodeMap.size() == capacity){
            DLList list = freqMap.get(minFreq);
            Node evict = list.removeLRU();
            nodeMap.remove(evict.key);
        }

        Node fresh = new Node(key, value);
        nodeMap.put(key, fresh);
        freqMap.computeIfAbsent(1, f -> new DLList()).addToTail(fresh);
        minFreq = 1;
    }

    private void bump(Node node){
        int freq = node.freq;
        DLList list = freqMap.get(freq);
        list.remove(node);

        if(list.size == 0 && freq == minFreq){minFreq++;}

        node.freq++;
        freqMap.computeIfAbsent(node.freq, f -> new DLList()).addToTail(node);
    }

}

/*
 * Time Complexity: O(1) per get/put
 * Space Complexity: O(capacity)
 */
