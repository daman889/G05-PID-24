import java.util.List;

public class StreamAPIDemo {
    public static void main(String[] args) {
        List<String> list = List.of("Hello" , "java" , "stream" , "dbms" , "jdbc");

     boolean allgreaterthan4 = list.stream().allMatch( s -> s.length() > 4);


     System.out.println(allgreaterthan4);

    }
    
}
