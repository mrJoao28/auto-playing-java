import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.util.Scanner;

public class main{
    public static void main(String[] args){
        String filePath = "audio-example.wav";
        File file = new File(filePath);

        try (Scanner scanner = new Scanner(System.in);AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);){
            
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

            String response = "";

            while(!response.equals("Q")){
                System.out.println("S = stop");
                System.out.println("R = reset");
                System.out.println("Q = quit");
                System.out.print("Enter your choice: ");

                response = scanner.nextLine().toUpperCase();

                switch(response){
                    case "B" : clip.start();
                    case "S" : clip.stop();
                    case "R" : clip.setMicrosecondPosition(0);
                    case "Q" : clip.close();
                    default : System.out.println("Invalid choice");
                }
            }

        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate this file ");
        }
        catch (UnsupportedAudioFileException e){
            System.out.println("Audio file is not supperted");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to access audio resource");
        }
        catch(IOException e){
            System.out.print("Something went wrong");
        }
        finally{
            System.out.println("The song ended");
 
        }
    }
}