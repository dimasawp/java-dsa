package com.dimasawp.dsa.tree;

public class BinarySearchTree {
    BinaryTreeNode root;

    // Tambah data (insert)
    public void insert (int data){
        root = insertRec(root, data);
    }

    private BinaryTreeNode insertRec(BinaryTreeNode root, int data){
        if (root == null){
            root = new BinaryTreeNode(data);
            return root;
        }

        if (data < root.data){
            root.left = insertRec(root.left, data);
        } else if (data > root.data){
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    // Cari data
    public boolean search(int data){
        return searchRec(root, data);
    }

    private boolean searchRec(BinaryTreeNode root, int data){
        if (root == null ) {
            return false;
        }

        if (root.data == data){
            return true;
        }

        return data < root.data ? searchRec(root.left, data) : searchRec(root.right, data);
    }

    // Cetak (inorder traversal)
    // Pakai inorder traversal -> karena BST akan selalu menempatkan angka lebih kecil disebelah kiri root, dan dengan inorder hasilnya akan berurutan (ascending => kecil - besar )
    public void inorder(){
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(BinaryTreeNode root){
        if (root != null){
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        System.out.print("Inorder traversal (sorted): ");
        bst.inorder();

        System.out.println("Cari 40: " + bst.search(40));
        System.out.println("Cari 90: " + bst.search(90));
    }
}
