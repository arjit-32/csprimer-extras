package class11_io_nio2_and_datetime.s1_classic_io_streams;

import java.io.*;

/**
 * ClassicIoDemo — Demonstrates byte streams, character streams,
 * buffering, and try-with-resources.
 */
public class ClassicIoDemo {

    public static void main(String[] args) throws IOException {
        System.out.println("=== 1. Writing & Reading with Buffering ===");
        File tempFile = File.createTempFile("classic_demo_", ".txt");
        tempFile.deleteOnExit(); // Clean up automatically

        // Writing with BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("Core Java Training Session");
            writer.newLine();
            writer.write("Module 10: Classical I/O and Streams");
            writer.newLine();
            writer.write("Buffered writes minimize expensive OS disk system calls.");
        }

        // Reading with BufferedReader
        System.out.println("Reading contents back from temp file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(tempFile))) {
            String line;
            int lineNum = 1;
            while ((line = reader.readLine()) != null) {
                System.out.printf("  [Line %d] %s%n", lineNum++, line);
            }
        }

        System.out.println("\n=== 2. Byte Stream Copy (Binary Safe) ===");
        byte[] sampleBinary = { 0x4A, 0x41, 0x56, 0x41 }; // "JAVA" in ASCII bytes
        ByteArrayInputStream byteIn = new ByteArrayInputStream(sampleBinary);
        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();

        int b;
        while ((b = byteIn.read()) != -1) {
            byteOut.write(b);
        }

        System.out.println("Copied raw bytes as String: " + byteOut.toString());
    }
}
