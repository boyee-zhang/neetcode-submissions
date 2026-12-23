class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(candidates,target, 0,new ArrayList<>());

        return res;
    }

    public void dfs(int[] nums,int target,int index,List<Integer> path)
    {
        if(target == 0)
        {
            res.add(new ArrayList<>(path));
            return;
        }

        if(index == nums.length)
        {
            return;
        }

        for(int i = index; i < nums.length; i ++)
        {

            if(i > index && nums[i] == nums[i - 1])
            {
                continue;
            }

            if (nums[i] > target) {
                break;
            }

            path.add(nums[i]);
            dfs(nums,target - nums[i],i + 1,path);
            path.removeLast();
        }

    }
}
