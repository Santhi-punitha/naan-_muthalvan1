public class program10 {
public static void main(String[] args) {
try {
int result = 10 / 0;
} catch (ArithmeticException e) {
System.out.println("Number cannot be divided by zero");
}
try {
String str = "abc";
int number = Integer.parseInt(str);
} catch (NumberFormatException e) {
System.out.println("Number format Exception");
}
try {
int[] numbers = new int[5];
numbers[10] = 100;
} catch (ArrayIndexOutOfBoundsException e) {
System.out.println("Array Index Out of Bounds Exception");
}
try {
int[] negativeArray = new int[-5];
} catch (NegativeArraySizeException e) {
System.out.println("Array index cannot be zero" );
}
}
}