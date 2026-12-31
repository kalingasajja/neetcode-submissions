class MyHashSet {
    private BST[] map;
    private int size;

    public MyHashSet() {
        size = 10000;
        map = new BST[size];
       // Arrays.fill(arr,-1);
        
    }
    public int hash(int key){
        return key%size;
    }
    
    public void add(int key) {
        int bucket = hash(key);
        if(map[bucket]==null){
            map[bucket] = new BST();

        }
        map[bucket].add(key);

        
    }
    
    public void remove(int key) {
        int bucket = hash(key);
        if(map[bucket]==null){
            return;
        }
        map[bucket].remove(key);
        
    }
    
    public boolean contains(int key) {
        int bucket = hash(key);
        if(map[bucket]==null) return false;
        return map[bucket].contains(key);
        
    }
}

class Node {
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
        left = right = null;
    }
}

class BST{
    Node root = null;

    private Node insert(Node root, int val){
        if(root==null) return new Node(val);
        else if(root.val>val) root.left = insert(root.left,val);
        else if(root.val<val) root.right = insert(root.right,val);

        return root;
    }

    private Node delete(Node root, int val){
        if(root==null) return root;
        else if(root.val>val) root.left = delete(root.left,val);
        else if(root.val<val) root.right = delete(root.right,val);
        else {
            if(root.left==null) return root.right;
            if(root.right==null) return root.left;

            Node temp = minValue(root.right);
            root.val = temp.val;
            root.right = delete(root.right,temp.val);
        }
        return root;
    }

    private Node minValue(Node root){
        while(root.left!=null) root = root.left;
        return root;
    }

    private boolean search(Node root,int val)
    {
        if(root==null) return false;
        if(root.val == val) return true;
        return (root.val>val)?  search(root.left,val): search(root.right,val);
    }

    public void add(int key){
        root = insert(root,key);
    }
    public void remove(int key){
        root = delete(root,key);
    }
    public boolean contains(int key) {
        return search(root,key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */