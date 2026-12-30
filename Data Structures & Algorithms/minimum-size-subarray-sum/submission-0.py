class Solution:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        left = 0
        total = 0
        result = float("inf")

        for right in range (len(nums)):
            total = total+nums[right]
            while total>=target:
                length = right-left+1
                result = min(result, length)
                total -= nums[left]
                left +=1

    
        return 0 if result ==float("inf") else result
        
        