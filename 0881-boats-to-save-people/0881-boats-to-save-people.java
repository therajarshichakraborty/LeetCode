class Solution {
  public int numRescueBoats(int[] people, int limit) {
    /* GREEDY */
    int boat = 0;
    int n = people.length;
    Arrays.sort(people);

    int i = 0, j = n - 1;

    while (i <= j) {
      if (people[i] + people[j] <= limit) {
        i++;
        j--;
        boat++;
      } else {
        j--;
        boat++;
      }
    }
    return boat;
  }
}