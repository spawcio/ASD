import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ASD2 {
    static int cmax = 1;
    static String finalAns = "";
    public static class Treee {

        String val;
        Treee l;
        Treee r;
        Treee parent;
        Treee trr;

        Treee() {
            this.val = "";
            l = null;
            r = null;
            parent = null;
        }

        public void insert(Treee tr, String value, char[] c) {
            if (c.length > cmax) {
                cmax = c.length;
            }
            for (char item : c) {
                if (item == 'L') {
                    if (tr.l == null) {
                        tr.l = new Treee();
                        tr.l.parent = tr;
                    }
                    tr = tr.l;
                } else if (item == 'R') {
                    if (tr.r == null) {
                        tr.r = new Treee();
                        tr.r.parent = tr;
                    }
                    tr = tr.r;
                }

            }
            tr.val = value;
        }

        public void get() {
            String tmpstr="";
            if (this.l!=null)
                this.l.get();
            if (this.r!=null)
                this.r.get();
            trr=this;

            if (trr.val.compareTo(finalAns)>0) {
                while (trr.parent != null) {
                    tmpstr += trr.val;
                    trr = trr.parent;
                }
            }else{
                if (trr.val.equals(String.valueOf(finalAns.charAt(0)))){
                    while (trr.parent != null) {
                        tmpstr += trr.val;
                        trr = trr.parent;
                    }
                }
            }
            tmpstr+=trr.val;
            if (tmpstr.compareTo(finalAns)>0){
                finalAns=tmpstr;
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(args[0]));
        String tmpstr = "";
        String[] strtab;
        Treee root = new Treee();
        while (sc.hasNextLine()) {
            tmpstr = sc.nextLine();
            strtab = tmpstr.split("\\s+");
            char[] c=new char[1];
            if (strtab.length == 2)
                c = strtab[1].toCharArray();
            root.insert(root, strtab[0], c);
        }
        root.get();
        System.out.println(finalAns);
    }
}