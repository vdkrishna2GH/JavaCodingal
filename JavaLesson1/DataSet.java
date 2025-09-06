public class DataSet {
    private double[] data;
    private int dataSize;
    private double sum;

    public DataSet() {
        data = new double[100];
        dataSize = 0;
        sum = 0;
    }

    public void add(double value) {
        data[dataSize] = value;
        dataSize++;
        sum += value;
    }

    public double getAverage() {
        return (dataSize == 0) ? 0 : sum / dataSize;
    }

    public double getStdDeviation() {
        double mean = getAverage();
        double sumofsquares = 0.0;
        for (int i = 0; i < dataSize; i++) {
            double diff = data[i] - mean;
            sumofsquares += diff * diff;
        }
        return Math.sqrt(sumofsquares / dataSize);
    }

    public static double calAverage(DataSet[] dataSets) {
        double total = 0.0;
        for (DataSet ds : dataSets) {
            total += ds.getAverage();
        }
        return total / dataSets.length;
    }

    @Override
    public String toString() {
        return "DataSet[Size=" + dataSize + ",Avg=" + getAverage() + "]";
    }
}
