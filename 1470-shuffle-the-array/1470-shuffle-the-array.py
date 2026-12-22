class Solution(object):
    def shuffle(self, nums, n):
        """
        :type nums: List[int]
        :type n: int
        :rtype: List[int]
        """
        set1=[]
        for i in range(n):
            set1.append(nums[i])

        set2=[]
        for i in range(n):
            set2.append(nums[i+n])

        ans=[]

        for i in range(n):
            ans.append(set1[i])
            ans.append(set2[i])

        return ans