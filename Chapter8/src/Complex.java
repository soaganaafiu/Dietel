public class Complex {
    private double realPart;
    private double imaginaryPart;

    public Complex(double realPart, double imaginaryPart){
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    public Complex addition(Complex secondNumber){

        double newRealPart = this.realPart + secondNumber.realPart;

        double newImaginaryPart = this.imaginaryPart + secondNumber.imaginaryPart;

        return new Complex(newRealPart, newImaginaryPart);
    }

    public Complex subtraction(Complex secondNumber){

        double newRealPart = this.realPart - secondNumber.realPart;

        double newImaginaryPart = this.imaginaryPart - secondNumber.imaginaryPart;

        return new Complex(newRealPart, newImaginaryPart);
    }

    public String toString() {
        if (imaginaryPart < 0) {
            return String.format("%.1f - %.1fi", realPart, Math.abs(imaginaryPart));
        }

        return String.format("%.1f + %.1fi", realPart, imaginaryPart);
    }
}
