import java.util.*;
public class greedy {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0;
        int j = 0;

        while (i < g.length && j < s.length) {

            if (s[j] >= g[i]) {
                i++;
                j++;
            } else {
                j++;
            }
        }
        return i;
    }
    
public boolean lemonadeChange(int[] bills) {

    int five = 0, ten = 0;

    for (int i = 0; i < bills.length; i++) {

        if (bills[i] == 5) {
            five++;

        } else if (bills[i] == 10) {

            if (five > 0) {
                five--;
                ten++;
            } else {
                return false;
            }

        } else {

            if (ten > 0 && five > 0) {
                ten--;
                five--;

            } else if (five >= 3) {
                five -= 3;

            } else {
                return false;
            }
        }
    }

    return true;
}
public static boolean canJump(int[] nums){
    int n = nums.length;
    int maxLen = 0;
    for(int i = 0;i<n;i++){
        if(i>maxLen) return false;
        maxLen = Math.max(maxLen,i+nums[i]);
    }
    return true;
}
public static boolean comp(int val1[],int val2[]){
    return val1[1]<val2[2];
}
public static int eraseOverlapIntervals(int[][] intervals){
    int n = intervals.length;
    Arrays.sort(intervals,(a,b)->Integer.compare(a[1], b[1]));
    int prev = 0;
        int count = 1;

        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= intervals[prev][1]) {
                prev = i;
                count++;
            }
        }
        return n - count;

}
public static int[][] insertInterval(int[][] intervals, int[] newInterval) {

    int n = intervals.length;
    int[][] res = new int[n + 1][2];

    int i = 0, k = 0;

    while (i < n && intervals[i][1] < newInterval[0]) {
        res[k++] = intervals[i++];
    }

    while (i < n && intervals[i][0] <= newInterval[1]) {
        newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
        newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
        i++;
    }

    res[k++] = newInterval;

    while (i < n) {
        res[k++] = intervals[i++];
    }

    return java.util.Arrays.copyOf(res, k);
}
public static int[][] merge(int[][]intervals){
    List<int[]>res = new ArrayList<>();
    if(intervals.length==0||intervals==null){
        return res.toArray(new int[0][]);
    }
    Arrays.sort(intervals,(a,b)->a[0]-b[0]); // This means sorting in ascending order
    int start = intervals[0][0];
    int end = intervals[0][1];

    for(int[] i:intervals){
        if(i[0]<=end){
            end = Math.max(end,i[1]);
        }else{
            res.add(new int[]{start,end});
            start = i[0];
            end = i[1];
        }
    }
    res.add(new int[]{start,end});
    return res.toArray(new int[0][]);
}
public static boolean checkValidString(String s){
    int n = s.length();
    int min=0,max=0;
    for(int i = 0;i<n;i++){
        if(s.charAt(i)=='('){
            min+=1;
            max+=1;
        }else if(s.charAt(i)==')'){
            min-=1;
            max-=1;
        }else{
            min-=1;
            max+=1;
        }
        if(min<0)min=0;
        if(max<0)return false;
    }
    return (min==0);
}
public int candy(int[] ratings) {
        int n = ratings.length;
        int cnt = 0;
        int[] candies = new int[n];
        for (int i = 0; i < n; i++) candies[i] = 1;
        for (int i = 1; i < n; i++)
            if (ratings[i] > ratings[i - 1])
                candies[i] = candies[i - 1] + 1;
        for (int i = n - 1; i > 0; i--) {
            if (ratings[i - 1] > ratings[i])
                candies[i - 1] = Math.max(candies[i] + 1, candies[i - 1]);
            cnt += candies[i - 1];
        }
        return cnt + candies[n - 1];
    }
    public static void main(String[] args){

    }
}
