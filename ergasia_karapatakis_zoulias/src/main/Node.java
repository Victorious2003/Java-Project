//region A.1
public class Node {

    protected int key;
    protected int count;
    protected int height;
    
    protected Node left;
    protected Node right;

    public void Setkey(int key){

        this.key = key;

    }

    public int Getkey(){

        return key;
        
    }

    public void Setcount(int count){

        this.count = count;

    }

    public int Getcount(){

        return count;

    }

    public Node(int key){

        this.key = key;
        this.count = 1;
        this.left = null; // arxikopoiei tis anafores paidion se null
        this.right = null;
        
    }

}
//endregion A.1
