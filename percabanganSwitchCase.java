import java.util.Scanner;

public class percabanganSwitchCase {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan warna lampu");
        String lampu = input.next ();


        switch (lampu) {
            case "merah" :
              System.out.println("Stop");
            break;

            case "hijau":
            System.out.println("jalanin gass");
            

        
    }
    
}

}
