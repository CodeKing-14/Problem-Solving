# Given an integer array nums and an integer k, return the k most frequent elements within the array.

# The input may be unsorted. The answer is guaranteed to be unique.

# You may return the output in any order.

# Example 1:

# Input: nums = [1,2,2,3,3,3], k = 2

# Output: [2,3]
# Example 2:

# Input: nums = [7,7], k = 1

# Output: [7]


class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        frequency = {}

        for i in nums:
            frequency[i] = frequency.get(i, 0) + 1
        sorted_nums = sorted(frequency, key=lambda x: frequency[x], reverse=True)
        return sorted_nums[:k]


obj = Solution()
nums = [1, 2, 2, 3, 3, 3]
k = 2
print(obj.topKFrequent(nums, k))
