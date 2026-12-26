class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int arr[] = new int[101];
        for(int i = 0; i<bulbs.size(); i++){
            int val = bulbs.get(i);
            arr[val]++;
        }
        for(int i = 1; i<=100; i++){
            if(arr[i] %2 !=0){
                ans.add(i);
            }
        }
        return ans;
        
        
    }
}