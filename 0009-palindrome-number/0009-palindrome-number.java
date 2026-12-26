class Solution {
    public boolean isPalindrome(int y) {
        int x=y;
        if(x<0) return false;
        int a[]=new int[50];int n=0;int i=0;
        while(x>0){
            a[i++]=x%10;
            x/=10;
            n++;
        }
        for( i=n-1;i>=0;i--){
            int b=y%10;
            if(a[i]!=b) return false;
            y/=10;
        }
        return true;
    }
}