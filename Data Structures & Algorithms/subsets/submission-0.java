class Solution {
    //input - nums array
    //output return groups of subsets - <List<List<Integer> result
    int[] nums;
    List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        //choice: use all number in nums
        //basecase: if the path length equals the nums.length then we add it in a new array
        //constraint: no duplicate subsets
        //backtrack step: pop the last number added 
        this.nums = nums;
        List<Integer> current = new ArrayList<>();
        backTrack(0, current);
        return result;
    }

    public void backTrack(int pointer, List<Integer> current){
        //basecase:
        if(pointer == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[pointer]);
        backTrack(pointer+1, current);
        current.remove(current.size() - 1);
        backTrack(pointer+1, current);
    }
}
