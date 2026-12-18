package com.meng.oneday.leetcode.editor.cn;

class SortArray912 {
    /**
     * 解答成功:
     * 	执行耗时:26 ms,击败了84.77% 的Java用户
     * 	内存消耗:79.1 MB,击败了91.69% 的Java用户
     * @param nums
     * @return
     */
    public int[] sortArray(int[] nums) {
        if (nums.length == 1){
            return nums;
        }
        int[] temp = new int[nums.length];
        mergeSort(nums,0,nums.length-1,temp);
        return nums;
    }

    /**
     * 归并排序
     * @param nums
     * @param l
     * @param r
     * @param temp
     */
    private void mergeSort(int[] nums, int l, int r, int[] temp) {
        if (l >= r){
            return;
        }
        int mid = l + (r - l) / 2;
        mergeSort(nums,l,mid,temp);
        mergeSort(nums,mid+1,r,temp);
        merge(nums,l,mid,r,temp);
    }

    private void merge(int[] nums, int l, int mid, int r, int[] temp) {
        int i = l,j = mid + 1,k = l;
        while (i <= mid && j <= r){
            if (nums[i] <= nums[j]){
                temp[k++] = nums[i++];
            }else {
                temp[k++] = nums[j++];
            }
        }
        while (i <= mid){
            temp[k++] = nums[i++];
        }
        while (j <= r){
            temp[k++] = nums[j++];
        }
        System.arraycopy(temp, l, nums, l, r + 1 - l);
    }
}
