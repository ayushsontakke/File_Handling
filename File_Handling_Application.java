import java.io.*;
import java.util.Scanner;

public class File_Handling_Application{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the path of input file: ");
        String path = sc.nextLine();

        File file = new File(path);

        if(!file.exists() || !file.isFile()){
            System.out.println("File Does Not Exist");
            return;
        }     

        File outputFile = new File(file.getParent(), "output.txt");
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try(BufferedReader br = new BufferedReader(new FileReader(file));
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        ){
           String lc;
            while((lc=br.readLine())!=null){
                lineCount++;
                charCount+=lc.length();

                String []words = lc.trim().split("\\s+");
                if(!lc.trim().isEmpty()){
                    wordCount+=words.length;
                    bw.write(lc.toUpperCase());
                    bw.write("\n");
                }
            }
            bw.newLine();

            bw.newLine();
            bw.write("OUTPUT OF FILE");
            bw.newLine();
            bw.write("Count of Lines = "+ lineCount);
            bw.newLine();
            bw.write("Count of Words = "+wordCount);
            bw.newLine();
            bw.write("Count of Character: "+ charCount);

            System.out.println("File saved at: "+ outputFile.getAbsolutePath());
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }catch(IOException e){
            System.out.println("input/output exception found");
        }finally{
            sc.close();
        }
    }
}