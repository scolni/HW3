package il.ac.tau.cs.software1.polynomial;
// erease when running on github
/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		coefficients = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		int degree = coefficients.length - 1;
		while (degree > 0 && coefficients[degree] == 0) {
			degree--;
		}
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		return n < coefficients.length ? coefficients[n] : 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		if (n >= coefficients.length) {
			double[] larger = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				larger[i] = coefficients[i];
			}
			coefficients = larger;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		Polynomial result = new Polynomial(coefficients);
		for (int i = polynomial.getDegree(); i >= 0; i--) {
			result.setCoefficient(i, getCoefficient(i) + polynomial.getCoefficient(i));
		}
		return result;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		Polynomial result = new Polynomial(coefficients);
		for (int i = 0; i < result.coefficients.length; i++) {
			result.coefficients[i] *= a;
		}
		return result;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double value = 0;
		for (int i = getDegree(); i >= 0; i--) {
			value = value * x + coefficients[i];
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		Polynomial result = new Polynomial();
		for (int i = getDegree(); i > 0; i--) {
			result.setCoefficient(i - 1, i * coefficients[i]);
		}
		return result;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial first = getFirstDerivation();
		return first.computePolynomial(x) == 0 && first.getFirstDerivation().computePolynomial(x) != 0;
	}
}
