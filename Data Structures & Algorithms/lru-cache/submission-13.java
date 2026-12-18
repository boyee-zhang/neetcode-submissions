
class LRUCache {
    HashMap<Integer, Node> map;
    int cap;
    DlinkedList dl;

    class Node {
        int val;
        Node prev;
        Node next;
        int key;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    class DlinkedList {
        int size = 0;
        Node head;
        Node tail;

        DlinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
        }

        public Node remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            node.next = null;
            node.prev = null;
            dl.size--;

            return node;
        }

        public void add(Node node) {
            node.prev = tail.prev;
            node.next = tail;

            tail.prev.next = node;
            tail.prev = node;
            dl.size++;
        }
    }

    public LRUCache(int capacity) {
        map = new HashMap<>();
        cap = capacity;
        dl = new DlinkedList();
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            dl.remove(node);
            dl.add(node);

            return map.get(key).val;
        } else {
            return -1;
        }
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = dl.remove(map.get(key));
            node.val = value;

            dl.add(node);
            map.put(key, node);
        } else {
            Node node = new Node(key, value);

            if (dl.size >= cap) {
                Node delete = dl.remove(dl.head.next);
                map.remove(delete.key);
                dl.add(node);
            } else {
                dl.add(node);
            }

            map.put(key, node);
        }
    }
}
