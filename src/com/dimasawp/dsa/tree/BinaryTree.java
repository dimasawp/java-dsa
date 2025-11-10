package com.dimasawp.dsa.tree;

public class BinaryTree {
    BinaryTreeNode root;

    public BinaryTree(){
        root = null;
    }

    // Preorder Traversal (Root -> Left -> Right)
    void printPreorder(BinaryTreeNode node){
        if (node == null){
            return;
        }
        System.out.print(node.data + " ");
        printPreorder(node.left);
        printPreorder(node.right);
    }

    // Inorder Traversal (Left -> Root -> Right)
    void printInorder(BinaryTreeNode node){
        if (node == null){
            return;
        }
        printInorder(node.left);
        System.out.print(node.data + " ");
        printInorder(node.right);
    }

    // Postorder Traversal (Left -> Right -> Root)
    void printPostorder(BinaryTreeNode node){
        if (node == null){
            return;
        }
        printPostorder(node.left);
        printPostorder(node.right);
        System.out.print(node.data + " ");
    }

    // Method pemanggil (helper)
    void printPreorder(){printPreorder(root);}
    void printInorder(){printInorder(root);}
    void printPostorder(){printPostorder(root);}

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Buat tree contoh
        tree.root = new BinaryTreeNode(1);
        tree.root.left = new BinaryTreeNode(2);
        tree.root.right = new BinaryTreeNode(3);
        tree.root.left.left = new BinaryTreeNode(4);
        tree.root.left.right = new BinaryTreeNode(5);

        System.out.println("Preorder traversal: ");
        tree.printPreorder();
        System.out.println("\nInorder traversal: ");
        tree.printInorder();
        System.out.println("\nPostorder traversal: ");
        tree.printPostorder();
    }
}
