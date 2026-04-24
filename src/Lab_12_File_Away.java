import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Lab_12_File_Away
{
    public static void main(String[] args)
    {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(null);

        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        if(result == JFileChooser.APPROVE_OPTION)
        {
            File selectedFile = chooser.getSelectedFile();

            try
            {
                Scanner fileScanner = new Scanner(selectedFile);

                while(fileScanner.hasNextLine())
                {
                    String line = fileScanner.nextLine();
                    lineCount++;

                    // Count characters
                    charCount += line.length();

                    // Count words
                    if(!line.trim().isEmpty())
                    {
                        String[] words = line.trim().split("\\s+");
                        wordCount += words.length;
                    }
                }

                fileScanner.close();

                // Print results
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Lines: " + lineCount);
                System.out.println("Words: " + wordCount);
                System.out.println("Characters: " + charCount);
            }
            catch (FileNotFoundException e)
            {
                System.out.println("Error: File not found.");
            }
        }
        else
        {
            System.out.println("No file selected.");
        }
    }
}