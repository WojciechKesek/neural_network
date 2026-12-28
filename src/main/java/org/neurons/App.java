package org.neurons;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        for (int i = 0; i < 4; i++) {
            double x1 = i/2;
            double x2 = i%2;

            double output = andFunction(x1, x2);
            System.out.printf("%d%d\t%d\n", (int)x1, (int)x2, (int)output);

            output = orFunction(x1, x2);
            System.out.printf("%d%d\t%d\n", (int)x1, (int)x2, (int)output);
        }
    }

    static double andFunction(double x1, double x2) {
        return neuron(new double[] {x1, x2}, new double[] {1, 1}, -1);
    }

    static double orFunction(double x1, double x2) {
        return neuron(new double[] {x1, x2}, new double[] {1, 1}, 0);
    }

    static double neuron(double[] input, double[] weight, double bias) {
        double sum = 0;
        for (int i = 0; i < input.length; i++) {
            sum += input[i] * weight[i];
        }
        sum += bias;
        return sum > 0 ? 1 : 0;
    }
}
