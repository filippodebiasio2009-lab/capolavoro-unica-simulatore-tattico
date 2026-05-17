import java.util.Random;

public class ReteNeurale {
    private Random ran = new Random();

    private int nInputs;
    private int nNeurons;

    private double[][] w; 
    private double[] b;
    private double[] wo; 
    private double bo;

    private double[] r;
    private double[] a;

    public ReteNeurale(int numeroInput, int numeroNeuroniNascosti) {
        this.nInputs = numeroInput;
        this.nNeurons = numeroNeuroniNascosti;

        r = new double[nNeurons];
        a = new double[nNeurons];
        w = new double[nNeurons][nInputs];
        b = new double[nNeurons];
        wo = new double[nNeurons];

        for(int j=0; j<nNeurons; j++) {
            for(int j2=0; j2<nInputs; j2++) {
                w[j][j2] = (ran.nextDouble() * 0.2) - 0.1;
            }
            b[j] = (ran.nextDouble() * 0.2) - 0.1;
            wo[j] = (ran.nextDouble() * 0.2) - 0.1;
        }
        bo = (ran.nextDouble() * 0.2) - 0.1;
    }

    public void addestra(double[][] datasetX, double[] datasetY, int epoche, double learningRate) {
        int nData = datasetX.length;
        
        for(int i=0; i<epoche; i++) {           
            double[][] grad_w = new double[nNeurons][nInputs];
            double[] grad_b = new double[nNeurons];
            double[] grad_wo = new double[nNeurons];
            double grad_bo = 0.0;
            
            for(int j=0; j<nData; j++) {
                double yPred = forward(datasetX[j]);
                grad_bo = backward(yPred, datasetY[j], datasetX[j], grad_w, grad_b, grad_wo, grad_bo);
            }
            updates(grad_w, grad_b, grad_wo, grad_bo, nData, learningRate);
        }
    }

    public double forward(double[] xRow) {
        for(int j=0; j<nNeurons; j++) {
            r[j] = b[j];
            for(int j2=0; j2<nInputs; j2++) {
                r[j] += w[j][j2] * xRow[j2]; 
            }
            a[j] = relu(r[j]);
        }

        double pred = bo;
        for(int j=0; j<nNeurons; j++) {
            pred += wo[j] * a[j];
        }
        return pred;
    }

    private double relu(double x) {
        return (x > 0) ? x : 0;
    }
    
    private double backward(double yPred, double yTarget, double[] xRow, double[][] grad_w, double[] grad_b, double[] grad_wo, double grad_bo) {
        double e = 2 * (yPred - yTarget);

        grad_bo += e;
        for (int j=0; j<nNeurons; j++) {
            grad_wo[j] += e * a[j];
            double blame = (r[j] > 0) ? wo[j] * e : 0;
            grad_b[j] += blame;
            for (int j2=0; j2<nInputs; j2++) {
                grad_w[j][j2] += blame * xRow[j2];
            }
        }
        return grad_bo; 
    }
    
    private void updates(double[][] grad_w, double[] grad_b, double[] grad_wo, double grad_bo, int nData, double lr) {
        for (int j=0; j<nNeurons; j++) {
            for (int j2=0; j2<nInputs; j2++) {
                w[j][j2] -= lr * (grad_w[j][j2] / nData);
            }
            b[j] -= lr * (grad_b[j] / nData);
            wo[j] -= lr * (grad_wo[j] / nData);
        }
        bo -= lr * (grad_bo / nData);
    }
}
