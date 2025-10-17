class Solution {
    public int distributeCandies(int[] candyType) {
        int n=candyType.length;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(candyType[i]);
        }
        int minres=n/2;
        int res=Math.min(minres,set.size());
        return res;
    }
}
