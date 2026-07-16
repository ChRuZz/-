public class ComplexNumber {
    public double real;
    public double im;
    public ComplexNumber(double real,double im)
    {
        this.real=real;
        this.im=im;
    }
    public ComplexNumber puls(ComplexNumber b) {
        double real = this.real + b.real;
        double im = this.im + b.im;
        return new ComplexNumber(real, im);
    }
}
