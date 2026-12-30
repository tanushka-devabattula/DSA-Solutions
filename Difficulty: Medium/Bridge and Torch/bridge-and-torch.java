 import java.util.Arrays;

     class Solution {
         public int minTime(int[] times) {
             Arrays.sort(times);
             int n = times.length;
             int totalTime = 0;

             while (n > 3) {
                 int choice1 = 2 * times[0] + times[n - 1] + times[n - 2];
                 int choice2 = times[0] + 2 * times[1] + times[n - 1];
                 totalTime += Math.min(choice1, choice2);
                 n -= 2;
             }

             if (n == 3) {
                 totalTime += times[0] + times[1] + times[2];
             } else if (n == 2) {
                 totalTime += times[1];
             } else if (n == 1) {
                 totalTime += times[0];
             }

             return totalTime;
         }
     }
