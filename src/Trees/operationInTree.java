package Trees;
class NodeTree {
    int val;
    NodeTree left;
    NodeTree right;

    public NodeTree(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}
class BinaryTree{
    NodeTree root;
    public BinaryTree(){
        root = null;
    }

    public void insert(int val){
        root = insertrec(root, val);
    }
    public NodeTree insertrec(NodeTree root, int val){
        if(root == null){
            root = new NodeTree(val);
            return root ;
        }
        else{
            if(val<root.val){
                root.left = insertrec(root.left , val);
            }
            else{
                root.right = insertrec(root.right , val);
            }
        }
        return root;
    }
    public void displayInorder(NodeTree root){
        if(root!=null){
            displayInorder(root.left);
            System.out.print(root.val+" ");
            displayInorder(root.right);
        }
    }
}
public class operationInTree {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.insert(5);
        tree.insert(10);
        tree.insert(4);
        tree.insert(6);
        tree.insert(8);
        tree.displayInorder(tree.root);
    }
}
