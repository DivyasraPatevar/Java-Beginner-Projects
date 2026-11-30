import java.io.FileInputStream;
class BinaryReadDemo {
public static void main(String[] args) throws Exception {
        FileInputStream image = new FileInputStream("photo.jpg");
int b1 = image.read();
System.out.println("First byte of image: " + b1);
image.close();
        FileInputStream audio = new FileInputStream("song.mp3");
int b2 = audio.read();
System.out.println("First byte of audio: " + b2);
audio.close();
        FileInputStream video = new FileInputStream("movie.mp4");
int b3 = video.read();
System.out.println("First byte of video: " + b3);
video.close();
        FileInputStream pdf = new FileInputStream("book.pdf");
int b4 = pdf.read();
System.out.println("First byte of PDF: " + b4);
pdf.close();
    }
}
