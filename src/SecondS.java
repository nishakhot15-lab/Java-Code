public class SecondS {
    public static void main(String[] args) {
        int[] a = {8,3,4,9};
        int minIndex = 0;
        int minElement = 0;

        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] <= a[minIndex]) {
                minIndex = i;

            }
            minElement = a[minIndex];

        }
        a[minIndex] = Integer.MAX_VALUE;
        int secondMin = a[0];
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] <= secondMin) {
                secondMin = a[i];

            }
        }

        System.out.println(minElement);
        System.out.println(secondMin);
    }
}