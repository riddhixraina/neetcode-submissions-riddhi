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
        result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backTrack(0, current);
        return result;
    }

    public void backTrack(int pointer, List<Integer> current){
        //basecase:
        if(pointer == nums.length){
            result.add(new ArrayList<>(current));
            return; //if the index reach last value in nums, return (the backtracking is done)
        }
        current.add(nums[pointer]); //choice to add that index value
        backTrack(pointer+1, current); //go to the next index and do the same
        current.remove(current.size() - 1); //choice to remove that value/ unchoose
        backTrack(pointer+1, current);//backtrack and see
    }
}
