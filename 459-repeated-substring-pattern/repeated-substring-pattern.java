// class Solution {
//     public boolean repeatedSubstringPattern(String s) {
//         int [] lps = new int [s.length()];
//         int n=s.length();
//         int i=1;
//         int len =0;
//         while (i<s.length()){
//             if(s.charAt(i)==s.charAt(len)){
//                 len++;
//                 lps[i]=len;
//                 i++;
//             }
//             else{
//                 if(len!=0){
//                     len=lps[len-1];
//                 }
//                 else{
//                     lps[i]=0;
//                     i++;
//                 }
//             }
//         }
//         if(lps[n-1]>0 && n%(n-lps[n-1])==0){
//             return true;
//         }

//         return false;
//     }
// }
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n=s.length();
        int [] lps = new int [n];
        int i=1;
        int len =0;
        while(i<n){
            if(s.charAt(i)==s.charAt(len)){
                len++;
                lps[i]=len;
                i++;
            }
            else{
                if(len!=0){
                    len=lps[len-1];
                }
                else{
                    lps[i]=0;
                    i++;
                }
            }

        }
        if(lps[n-1]>0 && n%(n-lps[n-1])==0){
            return true;
        }

        return false;
    }
}
// class Solution {
//     public boolean repeatedSubstringPattern(String s) {
//         int n = s.length();
//         int[] z = new int[n];
//         int left = 0, right = 0;

//         for (int i = 1; i < n; i++) {
//             // 1. Reuse previously computed Z-values inside the [left, right] Z-box
//             if (i <= right) {
//                 z[i] = Math.min(right - i + 1, z[i - left]);
//             }

//             // 2. Extend the match explicitly beyond the current Z-box
//             while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
//                 z[i]++;
//             }

//             // 3. Update the [left, right] Z-box boundaries if we extended further
//             if (i + z[i] - 1 > right) {
//                 left = i;
//                 right = i + z[i] - 1;
//             }

//             // 4. Check if the prefix of length i repeats cleanly to the end
//             if (z[i] == n - i && n % i == 0) {
//                 return true;
//             }
//         }

//         return false;
//     }
// }