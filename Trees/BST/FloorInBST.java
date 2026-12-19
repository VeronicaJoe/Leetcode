/*
Definition for Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    //Using Recursion
    public int findMaxFork1(Node root, int k) 
    {
        // code here.
        int[] floor = new int[1];
        floor[0] = -1;
        findFloor(root,k,floor);
        return floor[0];
    }
    private void findFloor(Node node,int k,int[] floor)
    {
        if(node==null)
        return;
        
        if(node.data<=k)
        {
            floor[0]=node.data;
            findFloor(node.right,k,floor);
        }
        else
        {
            findFloor(node.left,k,floor);
        }
    }
    //Using while loop
    public int findMaxFork(Node root, int k)
    {
        int floor = -1;
        while(root!=null)
        {
            if(root.data==k)
            {
                return root.data;
            }
            else if(root.data<k)
            {
                floor = root.data;
                //move to right - to find a greater element
                root = root.right;
            }
            else
            {
                root = root.left;
            }
        }
        return floor;
    }
}
