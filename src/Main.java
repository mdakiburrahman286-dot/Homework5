class OMasyvas<T> {

    private Object[] array;

    // Constructor
    public OMasyvas(int size) {
        array = new Object[size];
    }

    // Set method
    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Error description");
        }

        array[index] = value;
    }

    // Get method
    @SuppressWarnings("unchecked")
    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Error description");
        }

        return (T) array[index];
    }

    // toString method
    @Override
    public String toString() {
        String result = "[";

        for (int i = 0; i < array.length; i++) {

            if (i > 0) {
                result += ", ";
            }

            result += i + "=>\"" + array[i] + "\"";
        }

        result += "]";
        return result;
    }
}

public class Main {

    public static void main(String[] args) throws Exception {

        // Create a String array
        OMasyvas<String> students = new OMasyvas<>(3);

        // Set values
        students.set(0, "value1");
        students.set(1, "value2");
        students.set(2, "value3");

        // Get values
        System.out.println("Element 0: " + students.get(0));
        System.out.println("Element 1: " + students.get(1));
        System.out.println("Element 2: " + students.get(2));

        // Print complete array
        System.out.println(students);
    }
}