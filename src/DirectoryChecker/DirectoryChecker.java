package DirectoryChecker;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;


// Provides functions that return the contents of a directory as either a list of files or a formatted string.
// Computes the elapsed time and size of the directory as well.

public class DirectoryChecker {




    static final long startTime = System.nanoTime();;

    public static void main(String[] args) {

        String directoryName = "C:\\..."; // Change to desired filepath
        String fileList = checkDirectory(directoryName, true);

        System.out.println(fileList);

    }

    public static void elapsedTime(long input) {

        double value = input;
        int digits = -1;

        while (value > 1) {
            value = value / 10.0;
            digits++;
        }

        int temp = digits;
        digits = 0;
        while (temp > 1) {
            temp = temp - 3;
            digits++;
        }

        value = input / Math.pow(10.0, 3*digits);

        String output = "\nElapsed Time: %.3f ";
        switch ((int) digits) {
            case 1: // case with 1k ns = 1us
                output = output.concat("(us)\n");
                break;
            case 2: // case with 10^6 ns = 1ms
                output = output.concat("(ms)\n");
                break;
            case 3: // case with 10^9 ns = 1s
                output = output.concat("(s)\n");
                break;
            default:

                break;
        }
        System.out.printf(output, value);

    }


    /// Iterates through the given folder and its subfolders, saving each file's name and size information into a string.
    /// The function returns the string once complete.
    /// WARNING: HAS NO SAFETY CHECKS/STOPS!
    public static String checkDirectory(String directoryName, boolean fullNames) {
        File directory = new File(directoryName);

        if (!directory.isDirectory()) {
            return "Input is not a directory!";
        }

        String returnValue = "";
        int longestName = 0;
        File[] contents = directory.listFiles();
        ArrayList<File> fileList = new ArrayList<>();
        Queue<File> queue = new LinkedList<>();
        if (contents == null) {
            return "Input directory is empty";
        }

        do {

            for (File content : contents) {
                if (content.isDirectory()) {
                    queue.add(content);
                } else if (content.isFile()) {
                    fileList.add(content);
                    if (fullNames) {
                        longestName = Math.max(content.getName().length(), longestName);
                    }
                }
            }
            if (!queue.isEmpty()) {
                contents = queue.poll().listFiles();
            }
            else {
                contents = null;
            }


        } while (contents != null && contents.length > 0 || !queue.isEmpty());

        long totalSize = 0;
        for (File file : fileList) {
            if (fullNames) {
//                System.out.printf("File: %-50s \tSize = %d\n", file.getName(), file.length());
                returnValue = returnValue.concat(String.format("File: %-50s \tSize = %d\n", file.getName(), file.length()));
            }
            else {

                if (longestName <= 50) {
//                    System.out.printf(String.format("File: %%-%ds \tSize = %%d\n", longestName), file.getName(), file.length());
                    returnValue = returnValue.concat(String.format(String.format("File: %%-%ds \tSize = %%d\n", longestName), file.getName(), file.length()));
                }
                else {
//                    System.out.printf("File: %-50s \tSize = %d\n", file.getName().substring(0, 50), file.length());
                    returnValue = returnValue.concat(String.format("File: %-50s \tSize = %d\n", file.getName().substring(0, 50), file.length()));
                }

            }
            totalSize = totalSize + file.length();
        }

        if (totalSize >= 1073741824) {
            double GB = totalSize / 1073741824.0;
//            System.out.printf("\nTotal Size of Directory: \"%s\"\nSize = %.3f GB (%d Bytes)\n", directory.getName(), GB, totalSize);
            returnValue = returnValue.concat(String.format("\nTotal Size of Directory: \"%s\"\nSize = %.3f GB (%d Bytes)\n", directory.getName(), GB, totalSize));
        }
        else if (totalSize >= 1048576) {
            double MB = totalSize / 1048576.0;
//            System.out.printf("\nTotal Size of Directory: \"%s\"\nSize = %.3f MB (%d Bytes)\n", directory.getName(), MB, totalSize);
            returnValue = returnValue.concat(String.format("\nTotal Size of Directory: \"%s\"\nSize = %.3f MB (%d Bytes)\n", directory.getName(), MB, totalSize));
        }
        else if (totalSize >= 1024) {
            double KB = totalSize / 1024.0;
//            System.out.printf("\nTotal Size of Directory: \"%s\"\nSize = %.3f KB (%d Bytes)\n", directory.getName(), KB, totalSize);
            returnValue = returnValue.concat(String.format("\nTotal Size of Directory: \"%s\"\nSize = %.3f KB (%d Bytes)\n", directory.getName(), KB, totalSize));
        }
        else {
//            System.out.printf("\nTotal Size of Directory: \"%s\"\nSize = %d Bytes\n", directory.getName(), totalSize);
            returnValue = returnValue.concat(String.format("\nTotal Size of Directory: \"%s\"\nSize = %d Bytes\n", directory.getName(), totalSize));
        }

        elapsedTime(System.nanoTime() - startTime);

        return returnValue;
    }


    /// Goes through the given folder and its subfolders, saving all found files into an ArrayList. The function
    /// returns the list once complete.
    /// WARNING: HAS NO SAFETY CHECKS/STOPS!
    public static ArrayList<File> getFilesInDirectory(String directoryName, boolean fullNames) {
        File directory = new File(directoryName);

        if (!directory.isDirectory()) {
            return null;
        }

//        String returnValue = "";
        int longestName = 0;
        File[] contents = directory.listFiles();
        ArrayList<File> fileList = new ArrayList<>();
        Queue<File> queue = new LinkedList<>();
        if (contents == null) {
            return null;
        }

        do {

            for (File content : contents) {
                if (content.isDirectory()) {
                    queue.add(content);
                } else if (content.isFile()) {
                    fileList.add(content);
                    if (fullNames) {
                        longestName = Math.max(content.getName().length(), longestName);
                    }
                }
            }
            if (!queue.isEmpty()) {
                contents = queue.poll().listFiles();
            }
            else {
                contents = null;
            }


        } while (contents != null && contents.length > 0 || !queue.isEmpty());


        return fileList;
    }

}
