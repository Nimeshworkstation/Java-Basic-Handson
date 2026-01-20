public class Chapter9 {
    public static void main(String[] args) {

        int[][] numbers = new int[5][];
        numbers[0] = new int[4];
        numbers[1] = new int[4];
        numbers[2] = new int[4];
        numbers[3] = new int[4];
        numbers[4] = new int[4];

        String[][] studentTable = new String[5][10];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 9; j++) {
                studentTable[i][j] = "Value " + i;

                if (i == 0) {
                    studentTable[i][j] = "title";

                }

            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 9; j++) {
                System.out.print(studentTable[i][j] + "\t");
            }
            System.out.println();
        }
    }

}
