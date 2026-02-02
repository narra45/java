package ifelse;

public class ArraYS {



        int[] nums= {10, -5, 0, 25, 17, 60};


        public void printNumbers() {
            for (int i = 0; i < nums.length; i++) {
                System.out.println(nums[i]);
            }
        }


        public void validateNumbers() {
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] > 0) {
                    System.out.println(nums[i] + " is Positive");
                } else if (nums[i] < 0) {
                    System.out.println(nums[i] + " is Negative");
                } else {
                    System.out.println(nums[i] + " is Zero");
                }
            }
        }


        public int EvenNumbers() {
            int count = 0;

            for (int i = 0; i < nums.length; i++) {
                if (nums[i] % 2 == 0 && nums[i] != 0) {
                    count++;
                }
            }
            return count;
        }


        public int findMax() {
            int max = nums[0];

            for (int i = 1; i < nums.length; i++) {
                if (nums[i] > max) {
                    max = nums[i];
                }
            }
            return max;
        }







        String[] arr = {"Amazon", "Flipkart", "", "Myntra", "123Store", "Ajio"};


        public void printAll() {
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }
        }

        public int EmptyStrings() {
            int count = 0;

            for (int i = 0; i < arr.length; i++) {
                if (arr[i].length() == 0) {
                    count++;
                }
            }
            return count;
        }


    public String reverseString() {
            String str="srikanth";
            String reversed = "";


        for (int i=str.length()-1; i >= 0; i--) {
            reversed = reversed + str.charAt(i);
        }

        return reversed;
    }










    }










