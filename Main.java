
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.Formatter;
import java.util.HashMap;
public class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Please enter the path of the file");
        String a=sc.nextLine().trim();
        Scanner sc1=null;
        int k=0;
        Formatter f=null;
        HashMap<String, Integer> map = new HashMap<>();
        try {
            sc1 = new Scanner(Paths.get(a));
            while (sc1.hasNextLine()) {
                String[] arr = sc1.nextLine().split("[,\\.\\s]+");
                for (int i = 0; i < arr.length; i++) {
                    if (map.containsKey(arr[i])) {
                        map.put(arr[i], map.get(arr[i]) + 1);
                    } else {
                        map.put(arr[i], 1);
                    }
                }
                k += arr.length;
            }
                System.out.println("Total words: " + k);
                System.out.println("Unique words " + map.size());
                for (String key : map.keySet()) {
                    System.out.println(key + ": " + map.get(key));
                }
                f = new Formatter("word_stats.txt");
                f.format("Total words: %d \n", k);
                f.format("Unique words: %d \n", map.size());
                for (String key : map.keySet()) {
                    f.format("%s: %d \n", key, map.get(key));
                }

        }catch(Exception e){
                System.err.println("Something went wrong");
            }
        finally{
            if(f !=null){
                f.close();
            }
            if(sc1 !=null){
                sc1.close();
            }
        }
        System.out.println("Please enter the path of the file");
        String b=sc.nextLine().trim();
        System.out.println("Please enter the word you want to replace");
        String c=sc.nextLine().trim();
        System.out.println("Please enter the word you want to replace with");
        String d=sc.nextLine().trim();
        System.out.println("Please enter the path for the output file");
        String e=sc.nextLine().trim();

        Scanner sc2=null;
        Formatter f1=null;
        try{
            sc2= new Scanner(Paths.get(b));
            f1=new Formatter(e);
            while(sc2.hasNextLine()){
                String line= sc2.nextLine();
                String[] arr1 = line.split("[,\\.\\s]+");
                line = line.replace(c, d);
                f1.format("%s\n", line);

            }
            System.out.println("Replaced " + c + " with " + d  + " in q2.txt ");
        }catch(Exception ex){
            System.err.println("Something went wrong");
        }finally{
            if(f1 !=null){
                f1.close();
            }
            if(sc !=null){
                sc.close();
            }
            if(sc2 !=null){
                sc2.close();
            }
        }

    }
}

