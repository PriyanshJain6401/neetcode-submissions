class Solution {
    public boolean isPalindrome(String s) {
        int l=0; int r=s.length()-1;
        while(l<r){
            while(l<r && !Character.isLetterOrDigit(s.charAt(l))){
                l++;
            }
            while(r>l && !Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }
            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}


// My method was wrong as it was not checking for non-alphanumerics and also taking O(n) Space compelexity.

// class Solution {
//     public boolean isPalindrome(String s) {
//         String temp="";
//         for(int i=0;i<s.length();i++){
//             if(s.charAt(i) == ' '){
//                 continue;
//             }
//             temp+=s.charAt(i);
//         }
//         int i=0;
//         int j=temp.length()-1;
//         temp=temp.toLowerCase();
//         while(i<j){
//             if(temp.charAt(i)==temp.charAt(j)){
//                 i++;
//                 j--;
//             }else{
//                 return false;
//             }
//         }
//         return true;
//     }
// }
