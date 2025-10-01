import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ASD1 {

    public static void main(String[] args) throws FileNotFoundException {
        int res=1,tmpResMal=1,tmpResRos=1,sum,tmpSumMal=0,tmpSumRos=0,prevNum=0,tmp;
        boolean isRosnacy=false;
        Scanner sc = new Scanner(new File(args[0]));
        prevNum+=sc.nextInt();
        tmpSumMal+=prevNum;
        tmpSumRos+=prevNum;
        sum=prevNum;

        while(sc.hasNextInt()){
            tmp=sc.nextInt();
            if (tmp!=prevNum)
                isRosnacy= tmp > prevNum;

            if (tmpResMal >res|| tmpResRos>res) {
                if (tmpResMal > tmpResRos) {
                    res = tmpResMal;
                    sum = tmpSumMal;
                } else {
                    res = tmpResRos;
                    sum = tmpSumRos;
                }
            }
            if (isRosnacy&&tmp!=prevNum){
                tmpResRos++;
                if (tmpResRos==1){
                    tmpSumRos += prevNum;
                    tmpResRos++;
                }
                tmpSumRos += tmp;
                tmpResMal = 0;
                tmpSumMal = 0;
            }else if (!isRosnacy&&tmp!=prevNum){
                tmpResMal++;
                if (tmpResMal==1){
                    tmpSumMal += prevNum;
                    tmpResMal++;
                }
                tmpSumMal += tmp;
                tmpResRos = 0;
                tmpSumRos = 0;
            }
            if (tmp==prevNum)
            {
                if (tmpResMal==0){
                    tmpResMal++;
                    tmpSumMal+=tmp;
                }
                if (tmpResRos==0){
                    tmpResRos++;
                    tmpSumRos+=tmp;
                }
                tmpResMal++;
                tmpResRos++;
                tmpSumRos+=tmp;
                tmpSumMal+=tmp;
            }
            prevNum=tmp;
        }

        if (tmpResMal >res|| tmpResRos>res) {
            if (tmpResMal > tmpResRos) {
                res = tmpResMal;
                sum = tmpSumMal;
            } else {
                if (tmpResMal!=tmpResRos){
                    res = tmpResRos;
                    sum = tmpSumRos;
                }
            }
        }
        System.out.println(res+" "+sum);
    }
}
