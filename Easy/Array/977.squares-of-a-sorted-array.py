"""
977. Squares of a Sorted Array
Difficulty: Easy
https://leetcode.com/problems/squares-of-a-sorted-array/

──────────────────────────────────────────────────

Given an integer array nums sorted in non-decreasing order, return an
array of the squares of each number sorted in non-decreasing order.



Example 1:

Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].

Example 2:

Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]



Constraints:

	• 1 <= nums.length <= 10^4

	• -10^4 <= nums[i] <= 10^4

	• nums is sorted in non-decreasing order.



Follow up: Squaring each element and sorting the new array is very
trivial, could you find an O(n) solution using a different approach?
O(n) in time
O(1) in space
"""

class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        ans = list()
        left = 0
        right = len(nums) - 1

        while left <= right:
            leftSquare = nums[left] ** 2
            rightSquare = nums[right] ** 2

            ans.append(max(leftSquare, rightSquare))
            if leftSquare > rightSquare:
                left = left + 1
            else:
                right = right - 1
        return ans[::-1]
