import java.util.LinkedList;
public class Tugas1StrukturData {
    public static void main(String[] args) {
        int StrukturBaris;
        String KataBaru = "Deklarasi tipe data String";
        int[] empatAngka = {7,10,20,30};
        System.out.println(empatAngka[2]);
        String[][] Angka = {
            {"1","3","5"},
            {"14","19","20"},
            {"22","27","29"}
        };
        System.out.println(Angka[1][2]);
        LinkedList<Integer> listAngka = new LinkedList<>();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);
        System.out.println(listAngka.get(0));
    }
}
