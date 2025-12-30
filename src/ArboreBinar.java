import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.Scanner;

public class ArboreBinar<E> {
    public static class Nod<E> {
        private E info;
        private Nod<E> stg;
        private Nod<E> dr;

        Nod(E info) {
            this.info = info;
        }

        public void setStg(Nod<E> stg) {
            this.stg = stg;
        }

        public void setDr(Nod<E> dr) {
            this.dr = dr;
        }

        @Override
        public String toString() {
            return info.toString();
        }
    }

    private Nod<E> radacina = null;

    public ArboreBinar() {
    }

    public ArboreBinar(Nod<E> radacina) {
        this.radacina = radacina;
    }

    public boolean isEmpty() {
        return radacina == null;
    }

    // Traversare RSD
    public void RSD() {
        RSDrec(radacina);
        System.out.println();
    }

    private void RSDrec(Nod<E> x) {
        if (x == null) return;
        System.out.print(x + " ");
        RSDrec(x.stg);
        RSDrec(x.dr);
    }

    // Traversare SRD
    public void SRD() {
        SRDrec(radacina);
        System.out.println();
    }

    private void SRDrec(Nod<E> x) {
        if (x == null) return;
        SRDrec(x.stg);
        System.out.print(x + " ");
        SRDrec(x.dr);
    }

    // Traversare SRD
    public void SDR() {
        SDRrec(radacina);
        System.out.println();
    }

    private void SDRrec(Nod<E> x) {
        if (x == null) return;
        SDRrec(x.stg);
        SDRrec(x.dr);
        System.out.print(x + " ");
    }

    public void height() {
        int h = heightREC(radacina);
        System.out.println("Inaltimea:" + h);
    }

    private int heightREC(Nod<E> x) {
        if (x == null)
            return 0;
        int leftHeight = heightREC(x.stg);
        int rightHeight = heightREC(x.dr);
        return 1 + Math.max(leftHeight, rightHeight);
    }

    public void size() {
        int s = sizeREC(radacina);
        System.out.println("Numarul de noduri:" + s);
    }

    private int sizeREC(Nod<E> x) {
        if (x == null)
            return 0;
        return 1 + sizeREC(x.stg) + sizeREC(x.dr);
    }

    public void nrFrunze() {
        int f = nrFrunzeREC(radacina);
        System.out.println("Numarul de frunze:" + f);
    }

    private int nrFrunzeREC(Nod<E> x) {
        if (x == null)
            return 0;
        if (x.stg == null && x.dr == null) {
            return 1;
        }
        return nrFrunzeREC(x.stg) + nrFrunzeREC(x.dr);
    }

    public void citireDinFisier(Scanner sc) {
        radacina = citireRec(sc);
    }

    private Nod<E> citireRec(Scanner sc) {
        String token = sc.next();
        if (token.equalsIgnoreCase("#"))
            return null;
        Nod<E> nod = new Nod<>((E) token);
        nod.stg = citireRec(sc);
        nod.dr = citireRec(sc);
        return nod;
    }

    public void citireExpDinScanner(Scanner sc) {
        radacina = citireExp(sc);
    }


    private Nod<E> citireExp(Scanner sc) {
        String token = sc.next();
        Nod<E> nod = new Nod<>((E)token);
        if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
            nod.stg = citireExp(sc);
            nod.dr = citireExp(sc);
        }

        return nod;
    }

    public void afisarePeNiveluri(){
        LinkedList <Nod<E>> queue=new LinkedList<>();
        queue.add(radacina);
        while(!queue.isEmpty()){
            Nod <E> nod=queue.poll();
            System.out.println(nod);
            if(nod.stg != null) queue.add(nod.stg);
            if(nod.dr  != null) queue.add(nod.dr);
        }
    }





}