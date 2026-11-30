import java.io.FileInputStream;
import java.io.IOException;
public class ByteArrayInputExample 
{
public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("input.txt");
byte[] buffer = new byte[7];
int n = fis.read(buffer);
System.out.println("Bytes read: " + n);
for (byte b : buffer) {
System.out.print((char) b);
        }
fis.close();
		System.out.println("\nText file reading completed");
    }
}