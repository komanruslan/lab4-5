import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

abstract class Pair {
    public abstract Pair add(Pair other);
    public abstract Pair subtract(Pair other);
    public abstract Pair multiply(Pair other);
    public abstract double getNumericValue();
}

class Complex extends Pair implements Comparable<Complex> {
    private double real;
    private double imag;

    public Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    public double getModulus() {
        return Math.sqrt(real * real + imag * imag);
    }

    @Override
    public double getNumericValue() {
        return getModulus();
    }

    @Override
    public int compareTo(Complex other) {
        return Double.compare(this.getModulus(), other.getModulus());
    }

    @Override
    public Pair add(Pair other) {
        Complex c = (Complex) other;
        return new Complex(this.real + c.real, this.imag + c.imag);
    }

    @Override
    public Pair subtract(Pair other) {
        Complex c = (Complex) other;
        return new Complex(this.real - c.real, this.imag - c.imag);
    }

    @Override
    public Pair multiply(Pair other) {
        Complex c = (Complex) other;
        double r = this.real * c.real - this.imag * c.imag;
        double i = this.real * c.imag + this.imag * c.real;
        return new Complex(r, i);
    }

    @Override
    public String toString() {
        return "Complex: " + real + (imag >= 0 ? " + " : " - ") + Math.abs(imag) + "i (|z|=" + String.format("%.2f", getModulus()) + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Complex)) return false;
        Complex c = (Complex) obj;
        return Double.compare(c.real, real) == 0 && Double.compare(c.imag, imag) == 0;
    }
}

class Rational extends Pair implements Comparable<Rational> {
    private int num;
    private int den;

    public Rational(int num, int den) {
        if (den == 0) den = 1;
        this.num = num;
        this.den = den;
    }

    @Override
    public double getNumericValue() {
        return (double) num / den;
    }

    @Override
    public int compareTo(Rational other) {
        return Double.compare(this.getNumericValue(), other.getNumericValue());
    }

    @Override
    public Pair add(Pair other) {
        Rational r = (Rational) other;
        int resNum = this.num * r.den + r.num * this.den;
        int resDen = this.den * r.den;
        return new Rational(resNum, resDen);
    }

    @Override
    public Pair subtract(Pair other) {
        Rational r = (Rational) other;
        int resNum = this.num * r.den - r.num * this.den;
        int resDen = this.den * r.den;
        return new Rational(resNum, resDen);
    }

    @Override
    public Pair multiply(Pair other) {
        Rational r = (Rational) other;
        return new Rational(this.num * r.num, this.den * r.den);
    }

    @Override
    public String toString() {
        return "Rational: " + num + "/" + den + " (" + String.format("%.2f", getNumericValue()) + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rational)) return false;
        Rational r = (Rational) obj;
        return this.num * r.den == r.num * this.den;
    }
}

class PairComparator implements Comparator<Pair> {
    @Override
    public int compare(Pair p1, Pair p2) {
        return Double.compare(p1.getNumericValue(), p2.getNumericValue());
    }
}

public class lab5_first {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        List<Complex> complexList = new ArrayList<>();
        List<Rational> rationalList = new ArrayList<>();

        try {
            System.out.print("Введіть шлях до файлу з комплексними числами (напр. complex.txt): ");
            String complexFile = console.readLine();
            readComplexFromFile(complexFile, complexList);

            System.out.print("Введіть шлях до файлу з раціональними дробами (напр. rational.txt): ");
            String rationalFile = console.readLine();
            readRationalFromFile(rationalFile, rationalList);

            System.out.println("\n--- Прочитані комплексні числа ---");
            printList(complexList);

            System.out.println("\n--- Прочитані раціональні дроби ---");
            printList(rationalList);

            Collections.sort(complexList);
            Collections.sort(rationalList);

            System.out.println("\n--- Відсортовані комплексні числа (Comparable) ---");
            printList(complexList);

            System.out.println("\n--- Відсортовані раціональні дроби (Comparable) ---");
            printList(rationalList);

            System.out.print("\nДодайте нове комплексне число (дійсна та уявна частини через пробіл, напр. 2.5 -4): ");
            String[] cParts = console.readLine().trim().split("\\s+");
            complexList.add(new Complex(Double.parseDouble(cParts[0]), Double.parseDouble(cParts[1])));

            System.out.print("Додайте новий раціональний дріб (чисельник та знаменник через пробіл, напр. 3 4): ");
            String[] rParts = console.readLine().trim().split("\\s+");
            rationalList.add(new Rational(Integer.parseInt(rParts[0]), Integer.parseInt(rParts[1])));

            Collections.sort(complexList);
            Collections.sort(rationalList);

            System.out.println("\n--- Оновлені та відсортовані комплексні числа ---");
            printList(complexList);

            System.out.println("\n--- Оновлені та відсортовані раціональні дроби ---");
            printList(rationalList);

            ArrayList<Pair> allPairs = new ArrayList<>();
            allPairs.addAll(complexList);
            allPairs.addAll(rationalList);

            Collections.sort(allPairs, new PairComparator());

            System.out.println("\n--- Загальний список Pair, відсортований через Comparator ---");
            printList(allPairs);

            System.out.print("\nВведіть назву вихідного файлу для збереження (напр. lab5_out.txt): ");
            String outFile = console.readLine();
            writePairsToFile(outFile, allPairs);

            System.out.println("Дані успішно збережено у файл " + outFile);

        } catch (Exception e) {
            System.out.println("Помилка виконання: " + e.getMessage());
        }
    }

    private static void readComplexFromFile(String path, List<Complex> list) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            throw new IOException("Файл не знайдено: " + path);
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\\s+");
                    list.add(new Complex(Double.parseDouble(parts[0]), Double.parseDouble(parts[1])));
                }
            }
        }
    }

    private static void readRationalFromFile(String path, List<Rational> list) throws IOException {
        File file = new File(path);
        if (!file.exists()) {
            throw new IOException("Файл не знайдено: " + path);
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("[\\s/]+");
                    list.add(new Rational(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));
                }
            }
        }
    }

    private static <T> void printList(List<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    private static void writePairsToFile(String path, List<Pair> list) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (Pair p : list) {
                bw.write(p.toString());
                bw.newLine();
            }
        }
    }
}