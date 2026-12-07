class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int mx = 0;
        List<Boolean> res = new ArrayList();
        for(int i = 0 ; i < candies.length ; i++) {
            if(candies[i] > mx) mx = candies[i];
        }
         for(int i = 0 ; i < candies.length ; i++) {
           res.add(candies[i] + extraCandies >= mx);
        }
         return res;
    }
}