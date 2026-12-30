class Solution {
    private int getLeft(int i)
    {
        return i*2+1;
    }
    private int getRight(int i)
    {
        return i*2+2;
    }
    public boolean isMaxHeap(int[] arr) 
    {
        // code here
        //top-down approach
        //In a tree we have n/2 - leaf nodes
        int n = arr.length;
        int non_leaf_nodes = (n/2)-1;
        for(int i=0;i<=non_leaf_nodes;i++)
        {
            int l = getLeft(i);
            int r = getRight(i);
            if(l<arr.length&&arr[i]<arr[l]||(r<arr.length&&arr[i]<arr[r]))
            return false;
        }
        return true;
    }
}
