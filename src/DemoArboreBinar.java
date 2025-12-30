import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DemoArboreBinar {
    public static ArboreBinar<String> constructieArb1() {
        ArboreBinar.Nod<String> noda = new ArboreBinar.Nod<>("a");
        ArboreBinar<String> arb = new ArboreBinar<>(noda);
        ArboreBinar.Nod<String> nodb = new ArboreBinar.Nod<>("b");
        noda.setStg(nodb);
        noda.setDr(new ArboreBinar.Nod<>("e"));
        nodb.setStg(new ArboreBinar.Nod<>("c"));
        nodb.setDr(new ArboreBinar.Nod<>("d"));
        return arb;
    }

    public static ArboreBinar<Integer> constructieArb2() {
        ArboreBinar.Nod<Integer> noda = new ArboreBinar.Nod<>(17);
        ArboreBinar<Integer> arb = new ArboreBinar<>(noda);
        ArboreBinar.Nod<Integer> nodb = new ArboreBinar.Nod<>(41);
        noda.setStg(nodb);
        ArboreBinar.Nod<Integer> nodc = new ArboreBinar.Nod<>(9);
        noda.setDr(nodc);
        nodb.setStg(new ArboreBinar.Nod<>(29));
        nodb.setDr(new ArboreBinar.Nod<>(6));
        nodc.setStg(new ArboreBinar.Nod<>(81));
        nodc.setDr(new ArboreBinar.Nod<>(40));

        return arb;
    }

    public static void main(String[] args) throws FileNotFoundException {
        ArboreBinar<String> arb = constructieArb1();
        System.out.println("RSD:");
        arb.RSD();
        System.out.println("SRD:");
        arb.SRD();
        System.out.println("SDR:");
        arb.SDR();
        ArboreBinar<Integer> arb2 = constructieArb2();
        System.out.println("RSD:");
        arb2.RSD();
        arb.height();
        arb.size();
        arb.nrFrunze();

        Scanner sc=new Scanner(new File("date.txt"));
        ArboreBinar<String> arb3=new ArboreBinar<>();
        arb3.citireDinFisier(sc);
        System.out.println("\nFISIER");
        arb3.RSD();

        Scanner sc2=new Scanner(new File("date2.txt"));
        ArboreBinar<String> arbExp = new ArboreBinar<>();
        arbExp.citireExpDinScanner(sc2);
        arbExp.RSD();

        arb3.afisarePeNiveluri();


    }
}