/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        left = right = null;
    }
} */

class Solution {
    //Recursive Solution:
    int findCeil1(Node root, int x) 
    {
        // code here
        int[] ceil = new int[1];
        ceil[0] = -1;
        getCeil(root,x,ceil);
        return ceil[0];
    }
    private void getCeil(Node node,int x,int[] ceil)
    {
        if(node==null)
        return;
        
        if(node.data>=x)
        {
            ceil[0]= node.data;
            //move left to get the a smaller val
            getCeil(node.left,x,ceil);
        }
        else
        {
            getCeil(node.right,x,ceil);
        }
    }
    //Using while loop:
    int findCeil(Node root,int x)
    {
        int ceil = -1;
        while(root!=null)
        {
            if(root.data==x)
            {
                return root.data;
            }
            else if(root.data>x)
            {
                ceil = root.data;
                root = root.left;
            }
            else
            {
                root = root.right;
            }
        }
        return ceil;
    }
}
