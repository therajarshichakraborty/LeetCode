class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        /*
        GREEDY
        1. sort the array in ascending order
        2. i=0, and j=n-1, score=0, maxScore=0
        while i<=j:
        3. if power >= token[i] ==> power -= tokens[i], score++, i++, store the maxScore value
        4. else if score >=1 ==> power -= token[i], , score--, j--
        5. else return maxScore
        */

        Arrays.sort(tokens);

        int n = tokens.length;
        int score = 0;
        int maxScore = 0;

        int i=0, j= n-1;

        while(i<=j){
          if(power>=tokens[i]){
            power -= tokens[i];
            score++;
            i++;

          maxScore = Math.max(maxScore, score);
          } else if(score>=1){
            power += tokens[j];
            score--;
            j--;
          }else {
            return maxScore;
          }
        }
      return maxScore;
    }
}