class MyHashMap {
    int size = 10000;
    BST[] map ;

    public MyHashMap() {
        map = new BST[size];


        
    }
    public int hash(int key){
        return key%size;
    }
    
    public void put(int key, int value) {
        int bucket = hash(key);
        if(map[bucket]==null) map[bucket]= new BST();
        map[bucket].put(key,value);
        
    }
    
    public int get(int key) {
        int bucket = hash(key);
        if(map[bucket]==null) return -1;
        return map[bucket].get(key);
        
    }
    
    public void remove(int key) {
        int bucket = hash(key);
        if(map[bucket]==null) return;
        map[bucket].remove(key);
        
    }
}


class Node {
    int pair[];
    Node left;
    Node right ;
    Node(int key,int value){
        pair = new int[2];
        pair[0] = key;
        pair[1] = value;
        left = right = null;


    }
}

class BST {
    Node root = null;

    public Node insert(Node root , int key,int val){
        if(root==null){
            return new Node(key,val);
        }
        if(root.pair[0]==key) {
            root.pair[1] = val;
            return root;
        }
        if(root.pair[0]> key) {
            root.left = insert(root.left,key,val);
        }
        else root.right = insert(root.right,key,val);
        return root;

    }
    

    public Node delete(Node root,int key){

        if(root==null) return root;

        if(root.pair[0]>key) root.left = delete(root.left,key);
        else if(root.pair[0]< key) root.right =  delete(root.right,key);
        else {
            if(root.left==null) return root.right;
            else if(root.right==null) return root.left;
            
                Node temp = minValueNode(root.right);
                root.pair = temp.pair;
                root.right = delete(root.right,temp.pair[0]);
           

        }
        return root;
    }

    public Node minValueNode(Node root){
        while(root.left!=null) root = root.left;
        return root;
    }

    public int retrieve(Node root,int key){
        if(root==null) return -1;
        if(root.pair[0]==key) return root.pair[1];
        else if(root.pair[0]<key) return retrieve(root.right,key);
        else return retrieve(root.left,key);


    }

    public void put(int key,int val){
        
        root = insert(root,key,val);
    }
    public void remove(int key){
        root = delete(root,key);
    }
    public int  get(int key){
        return retrieve(root,key);
    }
}


/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */