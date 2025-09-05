
// Đề bài : 
// Cho một mảng số nguyên nums
// trả về true nếu bất kỳ giá trị nào xuất hiện nhiều hơn một lần trong mảng
// nếu không thì trả về false.

import java.util.HashSet;

public class ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums){
        HashSet<Integer> seen = new HashSet<>();

         for (int num : nums) {
            if (seen.contains(num)){
                return true; // gặp số trùng
            }
            seen.add(num);
         }
         return false; // không có số trùng
    }
    public static void main(String[] args){
        int[] nums1 = {1,2,3,3};
        int[] nums2 = {1,2,3,4};
        int[] nums3 = {1,1,1,3,3,4,3,2,4,2};
        System.out.println(containsDuplicate(nums1));
        System.out.println(containsDuplicate(nums2));
        System.out.println(containsDuplicate(nums3));
    }
}
// Giải thích chạy ví dụ
//Trường hợp nums1 = [1, 2, 3, 3]
// seen = {}
// Gặp 1 → thêm vào set → {1}
// Gặp 2 → thêm vào set → {1,2}
// Gặp 3 → thêm vào set → {1,2,3}

// Gặp 3 (đã có trong set) → return true

// 👉 Kết quả: true

// Trường hợp nums2 = [1, 2, 3, 4]
// Gặp 1, 2, 3, 4 đều chưa có trong set → thêm hết vào.
// Không có số nào trùng.

// 👉 Kết quả: false

// Trường hợp nums3 = [1,1,1,3,3,4,3,2,4,2]
// Gặp 1, 3, 2 đã có trong set 
// → Kết quả: false