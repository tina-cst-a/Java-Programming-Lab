public class PackageDemo {
    public static void main(String[] args) {
        MathHelper math = new MathHelper();
        StringHelper str = new StringHelper();

        System.out.println("Sum: " + math.add(15, 25));
        System.out.println("Uppercase: " + str.toUpper("java programming"));
    }
}

// Package 1: mathops এর কাজ
class MathHelper {
    public int add(int a, int b) {
        return a + b;
    }
}

// Package 2: stringops এর কাজ
class StringHelper {
    public String toUpper(String text) {
        return text.toUpperCase();
    }
}
