public class Main {
    public static void main(String args[]) {
        DataSet dataSets = new DataSet();
        dataSets.add(10);
        dataSets.add(20);
        dataSets.add(30);
        dataSets.add(40);
        dataSets.add(50);
        System.out.println("SD: " + dataSets.getStdDeviation());

        DataSet[] dataSet = new DataSet[3];
        DataSet ds1 = new DataSet();
        ds1.add(2);
        ds1.add(4);
        ds1.add(6);

        DataSet ds2 = new DataSet();
        ds2.add(1);
        ds2.add(3);
        ds2.add(5);

        DataSet ds3 = new DataSet();
        ds3.add(11);
        ds3.add(22);

        dataSet[0] = ds1;
        dataSet[1] = ds2;
        dataSet[2] = ds3;

        System.out.println("Average of Average:" + DataSet.calAverage(dataSet));
    }
}
