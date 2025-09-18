import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class data {

   static Map<String, BankAcc> accounts = HashMap.newHashMap(9999);
    static ArrayList<Integer> usersIds = new ArrayList<>();
    static ArrayList<Integer> puplicIds = new ArrayList<>();
    static Map<Integer,Double> publicUserBalance = HashMap.newHashMap(9999);
    static  Map<Integer,Map<Integer,String>> usersTxs =  new HashMap<>(9999);
    //static Map<Integer,String> userTxs = new HashMap<>(10);

    static HashMap<Integer,String> addTxsArray(){
       HashMap<Integer,String> newMap = new HashMap<>();
        return newMap;
    }

}