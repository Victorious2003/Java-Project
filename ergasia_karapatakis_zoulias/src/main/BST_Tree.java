import java.util.ArrayList;
import java.util.List;

public class BST_Tree{

    private Node root;

//region B.1
    public int height(Node node){

        if (node == null){

            return 0;

        }

        return node.height;
        
    }

    public int getBalance(Node node){

        if (node == null){

            return 0;
            
        }

        return height(node.left) - height(node.right);

    }

    //x = parent node, y = left child
    public Node rightRotate (Node x){

        Node y = x.left;
        Node temp = y.right;

        // peristofi
        y.right = x;
        x.left = temp;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;


        return y;
    }

    public Node leftRotate (Node x){

        Node y = x.right;
        Node temp = y.left;

        // peristofi
        y.left = x;
        x.right = temp;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;

    }
    //endregion B.1
    
//region A.2
    public void insert(int key){

        Node newNode = new Node(key);

        // elegxos gia egkuro key(den prepei na einai null kai dekadikos)
        String keyStr = Integer.toString(key);

        if(keyStr == null || keyStr.contains(".")){

            throw new IllegalArgumentException("Key must be a non-null integer.");
            
        }

        key = Integer.parseInt(keyStr);

        if(root == null){
 
            root = newNode;

        }else{

            Node focusNode = root;

            Node parent;

            while(true){

                parent = focusNode;

                if(key < focusNode.Getkey()){

                    focusNode = focusNode.left;

                    if(focusNode == null){

                        parent.left = newNode;
                        return;

                    }

                }else if(key > focusNode.Getkey()){

                    focusNode = focusNode.right;

                    if(focusNode == null){

                        parent.right = newNode;
                        return;

                    }

                }else{

                    focusNode.Setcount(focusNode.Getcount() + 1);
                    return;
                    
                }

            }

        }

        newNode.height = 1 + Math.max(height(newNode.left), height(newNode.right));

        int balance = getBalance(newNode);

        //LL
        if (balance > 1 && key < newNode.left.key){

            leftRotate(newNode);

        }

        //RR
        if (balance < -1 && key > newNode.right.key){

            rightRotate(newNode);

        }

        //LR
        if (balance > 1 && key > newNode.left.key){

            newNode.left = leftRotate(newNode.left);
            rightRotate(newNode);

        }

        //RL
        if (balance < -1 && key < newNode.right.key){

            newNode.right = rightRotate(newNode.right);
            leftRotate(newNode);

        }

    }
    //endregion A.2

//region A.3
    public boolean delete(int key){

        Node focusNode = root;
        Node parent = root;

        boolean isLeft = true;

        while(focusNode.key != key){
            
            parent = focusNode;

            if(key < focusNode.key){

                isLeft = true;
                focusNode = focusNode.left;

            }else{

                isLeft = false;
                focusNode = focusNode.right;

            }

            if(focusNode == null){

                return false;

            }

        }
        
        //count > 1
        if(focusNode.Getcount() > 1){

            focusNode.Setcount(focusNode.Getcount() - 1);
            return true;

        }
        
        //gia fyllo
        if(focusNode.left == null && focusNode.right == null){

            if(focusNode == root){

                root = null;

            }else if(isLeft){

                parent.left = null;
                
            }else{

                parent.right = null;

            }
        //gia ena paidi    
        }else if(focusNode.right == null){

            if(focusNode == root){

                root = focusNode.left;

            }else if(isLeft){

                parent.left = focusNode.left;

            }else{

                parent.right = focusNode.left;

            }
        }else if(focusNode.left == null){

            if(focusNode == root){

                root = focusNode.right;

            }else if(isLeft){

                parent.left = focusNode.right;

            }else{

                parent.right = focusNode.right;

            }
        //gia duo paidia
        }else{

            Node replacement = getreplacementNode(focusNode);

            if(focusNode == root){

                root = replacement;

            }else if(isLeft){

                parent.left = replacement;
                
            }else{

                parent.right = replacement;

            }

            replacement.left = focusNode.left;

        }

        focusNode.height = 1 + Math.max(height(focusNode.left), height(focusNode.right));

        int balance = getBalance(focusNode);

        //LL
        if (balance > 1 && key < focusNode.left.key){

            leftRotate(focusNode);

        }

        //RR
        if (balance < -1 && key > focusNode.right.key){

            rightRotate(focusNode);

        }

        //LR
        if (balance > 1 && key > focusNode.left.key){

            focusNode.left = leftRotate(focusNode.left);
            rightRotate(focusNode);

        }

        //RL
        if (balance < -1 && key < focusNode.right.key){

            focusNode.right = rightRotate(focusNode.right);
            leftRotate(focusNode);

        }

        return true;

    }

    // to replacement egine me in-order successor
    public Node getreplacementNode(Node replacedNode){

        Node replacementParent = replacedNode;
        Node replacement = replacedNode;

        Node focusNode = replacedNode.right;
        
    while(focusNode != null){

        replacementParent = replacement;
        replacement = focusNode;
        focusNode = focusNode.left; 

    }

    if(replacement != replacedNode.right){

        replacementParent.left = replacement.right;
        replacement.right = replacedNode.right;

    }

    return replacement;
    
    }
    //endregion A.3

//region A.4
    //In Order Traversal
    public List<Integer> inOrderTraverse(){

        List<Integer> result = new ArrayList<>();

        inOrder(root, result);

        return result;

    }

    private void inOrder(Node node, List<Integer> result){

        if (node == null) return;

        inOrder(node.left, result);

        for (int i = 0; i < node.count; i++){

            result.add(node.key);

        }

        inOrder(node.right, result);

    }

    //Pre Order Traversal
    public List<Node> preOrderTraverse(){

        List<Node> result = new ArrayList<>();

        preOrder(root, result);

        return result;

    }

    private void preOrder(Node node, List<Node> result){

        if (node == null) return;

        result.add(node);   

        preOrder(node.left, result); 

        preOrder(node.right, result);  

    }

    public List<Node> postOrderTraverse(){

        List<Node> result = new ArrayList<>();

        postOrder(root, result);

        return result;

    }

    private void postOrder(Node node, List<Node> result){

        if (node == null) return;

        postOrder(node.left, result);

        postOrder(node.right, result); 

        result.add(node);          

    }

    //endregion A.4

//region B.2

    public Node search(Node node, int key){

        if(node == null || node.key == key){

            return node;
            
        }

        if (key < node.key){
            
            return search(node.left, key);

        }

        return search(node.right, key);
        
    }
    
    public void changeKey (int oldKey, int newKey){
        
        Node target = search(root, oldKey);

        if (target == null){  
            
            System.out.println("Key " + oldKey + " not found in the tree. Unable to change key.");
            
        }

        if (target.Getcount() > 1){

            target.Setcount(target.Getcount() - 1);

        } else {

            delete(oldKey);

        }

        insert(newKey);

    }
//endregion B.2
}