import java.util.Scanner;

public class PerhitunganDiskon {
    
    public class InnerPerhitunganDiskon {
        public static void main(String[] args) {
            double totalBeli,diskon,hargaAkhir,bayar,kembalian;

            Scanner input = new Scanner(System.in);
            System.out.println("Masukan Total Pembelian");
            totalBeli=input.nextDouble();

            if (totalBeli > 500000) {
                System.out.println("Mendapat Diskon 20%");
                diskon = (20/100) *totalBeli;
            }else if (totalBeli > 300000) {
                    System.out.println("Mendapat Diskon 15%");
                    diskon = (15/100) *totalBeli;
            }else if (totalBeli > 100000) {
                    System.out.println("Mendapat Diskon 10%");
                    diskon = (10/100) *totalBeli;
            }else{
                        System.out.println("Tidak Ada Diskon");
                        diskon=0;
                    }
                    
                        hargaAkhir = totalBeli - diskon;
                        System.out.println("Harga Akhir"+hargaAkhir);
                        System.out.println("Masukan Pembayaran");
                        bayar = input.nextDouble();
                        kembalian = bayar -hargaAkhir;
                        System.out.println("Kembalian anda "+kembalian);

                        
                    }
                    
                }
                
            }
        
    
        


