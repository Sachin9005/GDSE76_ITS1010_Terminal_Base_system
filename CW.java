import java.util.*;
import java.lang.*;

class CW{
    
    static String user = "Sachin";
    static String password = "1234";
    static String[] supId = {};
    static String[] supName = {};
    static String[] itemCategory = {};
    static int[][] itemSaCIndexes = {};
    static String[][] itemCordaDis = {};
    static double[] itemPrice = {};
    static int[] itemquntity = {};

    public static void printItemPUP(){
        System.out.println("+-------+-------+---------+--------------+-------+----------+");
        System.out.printf("| %-5s | %-5s | %-7s | %-12s | %-5s | %-8s |\n","SID", "CODE", "DESC", "PRICE", "QTY", "CAT");
        System.out.println("+-------+-------+---------+--------------+-------+----------+");

        for(int i = 0;i < itemPrice.length ; i++){
            System.out.printf("| %-5s | %-5s | %-7s | %12.2f | %5d | %-8s |\n",supId[(itemSaCIndexes[i][0])-1],itemCordaDis[i][0],itemCordaDis[i][1],itemPrice[i], itemquntity[i], itemCategory[(itemSaCIndexes[i][1])-1]);
        }
        System.out.println("+-------+-------+---------+--------------+-------+----------+");
    }

    public static void rankItemPUP(){
        Scanner input = new Scanner(System.in);
        System.out.println("+---------------------------------------------------------------------+");
        System.out.println("|                         RANKED UNIT PRICE                           |");
        System.out.println("+---------------------------------------------------------------------+\n");
        for(int i = 0; i < itemPrice.length - 1; i++) {
            for(int j = 0; j < itemPrice.length - i - 1; j++) {
                if(itemPrice[j] > itemPrice[j+1]) {
                    double temp1 = itemPrice[j];
                    itemPrice[j] = itemPrice[j+1];
                    itemPrice[j+1] = temp1;

                    int[] temp2 = itemSaCIndexes[j];
                    itemSaCIndexes[j] = itemSaCIndexes[j+1];
                    itemSaCIndexes[j+1] = temp2;

                    String[] temp3 = itemCordaDis[j];
                    itemCordaDis[j] = itemCordaDis[j+1];
                    itemCordaDis[j+1] = temp3;

                    int temp4 = itemquntity[j];
                    itemquntity[j] = itemquntity[j+1];
                    itemquntity[j+1] = temp4;

                }
            }
        }
        printItemPUP();
        System.out.print("Do you want to go stock manage page?(Y/N) : ");
        String respons = input.nextLine();
        if(respons.equals("y") || respons.equals("Y")){                           
            clearConsole();
            stockManagement();
            return;
                    
        } else if(respons.equals("n") || respons.equals("N")){
            clearConsole();
            homePage();
            return;                    
        }

    }

    public static void printitem(int j){
        System.out.printf("| %-4s | %-4s | %-7s | %12.2f | %4d |\n",supId[(itemSaCIndexes[j][0])-1],itemCordaDis[j][0],itemCordaDis[j][1],itemPrice[j],itemquntity[j]);

    }

    public static void viewItem(){
        Scanner input = new Scanner(System.in);
        System.out.println("+---------------------------------------------------------------------+");
        System.out.println("|                             VIWE ITEM                               |");
        System.out.println("+---------------------------------------------------------------------+\n");
        for(int i = 0 ; i < itemCategory.length;i++){
            System.out.println(itemCategory[i]+" : ");
            System.out.println("+------+------+---------+--------------+------+");
            System.out.printf("| %-4s | %-4s | %-7s | %-12s | %-4s |\n", "SID", "CODE", "DESC", "PRICE", "QTY");
            System.out.println("+------+------+---------+--------------+------+");
            for(int j =0; j < itemSaCIndexes.length;j++){
                if(itemCategory[(itemSaCIndexes[j][1])-1].equals(itemCategory[i])){
                    printitem(j);
                }
            }
            System.out.println("+------+------+---------+--------------+------+\n");
        }
        System.out.print("Do you want to go stock manage page?(Y/N) : ");
        String respons = input.nextLine();
        if(respons.equals("y") || respons.equals("Y")){                           
            clearConsole();
            stockManagement();
            return;
                    
        } else if(respons.equals("n") || respons.equals("N")){
            clearConsole();
            homePage();
            return;                    
        }
    }

    public static void printSW(int i){
          System.out.printf("| %-9s | %-11s | %12.2f | %11d | %-8s |\n",itemCordaDis[i][0],itemCategory[(itemSaCIndexes[i][1])-1],itemPrice[i], itemquntity[i], itemCordaDis[i][1]);
        
    }

    public static void getItemSW(){
        System.out.println("+-------------------------------------------------------------------------+");
        System.out.println("|                            SEARCH SUPPLIER                              |");
        System.out.println("+-------------------------------------------------------------------------+");

        outer:
        while(true){
            if(supId.length == 0){
            clearConsole();
            stockManagement();
            return;
            }
            Scanner input = new Scanner(System.in);
            System.out.print("Supplier ID   : ");
            String id = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < supId.length ; i ++){
            if(id.equals(supId[i])){                
                System.out.println("Supplier Name : "+supName[i]+'\n');                
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find supplier id. try again!\n");
            continue outer;
        }

        System.out.println("+-----------+-------------+--------------+-------------+----------+");
        System.out.printf("| %-9s | %-11s | %-12s | %-11s | %-8s |\n","ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
        System.out.println("+-----------+-------------+--------------+-------------+----------+");
        //serch items index
        for(int i = 0; i < itemSaCIndexes.length;i++){
            int index = (itemSaCIndexes[i][0])-1;
            if(index >= 0 && index < supId.length && supId[index].equals(id) ){                
                printSW(i);                
            }
        }
        System.out.println("+-----------+-------------+--------------+-------------+----------+");

        System.out.print("search succesfully! Do you want to another search?(Y/N) : ");
        String respons = input.nextLine();
        if(respons.equals("y") || respons.equals("Y")){                           
                clearConsole();
                System.out.println("+------------------------------------------------------------+");
                System.out.println("|                       SEARCH SUPPLIER                      |");
                System.out.println("+------------------------------------------------------------+");                                      
            } else if(respons.equals("n") || respons.equals("N")){
                clearConsole();
                stockManagement();
                return;                    
                    }
        }
        
    }

    public static void addItem(){
        System.out.println("+---------------------------------------------------------------------+");
        System.out.println("|                               ADD ITEM                              |");
        System.out.println("+---------------------------------------------------------------------+");
        Scanner input = new Scanner(System.in);
        Scanner inp = new Scanner(System.in);

        outer:
        while(true){
            System.out.print("Item code :");
            String code = inp.nextLine();
            if(itemCordaDis.length > 0){
                for(int i = 0 ; i < itemCordaDis.length ;i++){
                    if(code.equals(itemCordaDis[i][0])){
                        System.out.println("Item cord is alredy used! try another code.\n");
                        continue outer;
                    }
                }
            }
            System.out.println("\nSupplier List :");
            System.out.println("+-------+-------------+----------------+");
            System.out.printf ("|   %s   | %-11s | %-14s |\n","#","SUPPLIER ID","SUPPLIER NAME");
            System.out.println("+-------+-------------+----------------+");

                for(int i = 0;i<supId.length;i++){
                    System.out.printf ("|   %s   | %-11s | %-14s |\n",i+1,supId[i],supName[i]);
                }
                System.out.println("+-------+-------------+----------------+");
            int respons1 = 0;
            while(true){
                System.out.print("\nEnter the supplier number > ");
                int num1 = input.nextInt();
                if(num1 > 0 && num1 <= supId.length){
                    respons1 = num1;
                    break;
                } else{
                    System.out.println("Invalid supplier number. Try again.");
                }
            }

            System.out.println("\nItem Categories :");
            System.out.println("+-------+------------------+");
            System.out.printf ("|   %s   | %-16s |\n","#","CATEGORY NAME");
            System.out.println("+-------+------------------+");

            for(int i = 0;i<itemCategory.length;i++){
                System.out.printf ("|   %s   | %-16s |\n",i+1,itemCategory[i]);
            }
            System.out.println("+-------+------------------+");

            int respons2 = 0;
            while(true){
                System.out.print("\nEnter the category number > ");
                int num2 = input.nextInt();
                if(num2 > 0 && num2 <= itemCategory.length){
                    respons2 = num2;
                    break;
                } 
                System.out.println("Invalid category number. Try again.");
                
            }
            //add supplier and category indexes + 1
            int[][] newArray1 = new int[itemSaCIndexes.length+1][2];
                for(int i=0; i<itemSaCIndexes.length; i++) {
                    newArray1[i] = itemSaCIndexes[i];
                }
                    newArray1[newArray1.length-1][0] = respons1;
                    newArray1[newArray1.length-1][1] = respons2;
                    itemSaCIndexes = newArray1;

            System.out.print("\nDiscription : ");
            String dis = inp.nextLine();
            String[][] newArray2 = new String[itemCordaDis.length+1][2];
            for(int i=0; i<itemCordaDis.length; i++) {
                newArray2[i] = itemCordaDis[i];
            }
                newArray2[newArray2.length-1][0] = code;
                newArray2[newArray2.length-1][1] = dis;
                itemCordaDis = newArray2;
                //get and add price of item
            System.out.print("Unit Price  : ");
            double price = input.nextDouble();
            double[] newArray3 = new double[itemPrice.length+1];
            for(int i=0; i<itemPrice.length; i++) {
                newArray3[i] = itemPrice[i];
                }
                newArray3[newArray3.length-1] = price;
                itemPrice = newArray3;

            //get and add quntity of item
            System.out.print("Qty on hand : ");
            int qty = input.nextInt();
            int[] newArray4 = new int[itemquntity.length+1];
            for(int i=0; i<itemquntity.length; i++) {
                newArray4[i] = itemquntity[i];
                }
                newArray4[newArray4.length-1] = qty;
                itemquntity = newArray4;

            System.out.print("\nadded succesfully! Do you want to add another item ?(Y/N) : ");
            String respons3 = inp.nextLine();
            if(respons3.equals("y") || respons3.equals("Y")){                           
                clearConsole();
                System.out.println("+---------------------------------------------------------------------+");
                System.out.println("|                               ADD ITEM                              |");
                System.out.println("+---------------------------------------------------------------------+");                                      
                } else if(respons3.equals("n") || respons3.equals("N")){
                    clearConsole();
                    stockManagement();
                    return;                    
                }
        }

        
    }
    
    public static void check(){
        System.out.println("+---------------------------------------------------------------------+");
        System.out.println("|                               ADD ITEM                              |");
        System.out.println("+---------------------------------------------------------------------+");
        Scanner input = new Scanner(System.in);
        if(itemCategory.length == 0){
            System.out.println("OOPS! It seems that you don't have any item categories in the system.");
            System.out.print("Do you want to add a new supplier?(Y/N) : ");
                String respons = input.nextLine();
                if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    addItemCat();
                    return;                    
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    stockManagement();
                    return;                    
                }       
        }        
        else if(supId.length == 0){
            System.out.println("OOPS! It seems that you don't have any suppliers in the system.");
            System.out.print("Do you want to add a new supplier?(Y/N) : ");
                String respons = input.nextLine();
                if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    addSuplier();
                    return;                    
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    stockManagement();
                    return;                    
                }       
        } else{
            clearConsole();
            addItem();
            return;
        }

    }

    public static void updateItemCat(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                   UPDATE ITEM CATEGORY                  |");
        System.out.println("+---------------------------------------------------------+");

        Scanner input = new Scanner(System.in);

        outer:
        while(true){
            if(itemCategory.length == 0){
            clearConsole();
            manageItemCat();
            return;
        }
            System.out.print("Enter Item Category : ");
            String cat = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < itemCategory.length ; i ++){
            if(cat.equals(itemCategory[i])){               
                System.out.print("Enter the new Category name : ");
                String newName = input.nextLine();
                itemCategory[i] = newName;
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find item category. try again!\n");
            continue outer;
        }
            System.out.print("Update succesfully! Do you want to update another item category?(Y/N) : ");
            String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                   UPDATE ITEM CATEGORY                  |");
                    System.out.println("+---------------------------------------------------------+");                                      
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    manageItemCat();
                    return;                    
                }

        }
    }

    public static void deleteCat(int indexD){

        String[] newItemCat = new String[itemCategory.length - 1];        
        int index = 0;

        for (int i = 0; i < itemCategory.length; i++) {
            if (i == indexD) continue;
                newItemCat[index] = itemCategory[i];
                index++;
        }
        itemCategory = newItemCat;
    }

    public static void deleteItemCat(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                   DELETE ITEM CATEGORY                  |");
        System.out.println("+---------------------------------------------------------+");

        outer:
        while(true){
            if(itemCategory.length == 0){
            clearConsole();
            manageItemCat();
            return;
        }
            Scanner input = new Scanner(System.in);
            System.out.print("Item Category : ");
            String category = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < itemCategory.length ; i ++){
            if(category.equals(itemCategory[i])){
                deleteCat(i);
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find item category. try again!\n");
            continue outer;
        }
            System.out.print("Delete succesfully! Do you want to delete another item category ?(Y/N) : ");
            String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                DELETE ITEM CATEGORY                     |");
                    System.out.println("+---------------------------------------------------------+");                                      
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    manageItemCat();
                    return;                    
                }

        }

    }

    public static void addItemCat(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                    ADD ITEM CATEGORY                    |");
        System.out.println("+---------------------------------------------------------+");
        Scanner input = new Scanner(System.in);

        outer :     
        while(true){                       
            System.out.print("Enter the new item category : ");
            String catnext = input.nextLine();            
            
                for(String cat : itemCategory) {
                    if(catnext.equals(cat)) {
                        System.out.println("alredy exists. try another category!\n");
                        continue outer;
                    }
                }
            

            String[] newArray = new String[itemCategory.length+1];
                for(int i=0; i<itemCategory.length; i++) {
                newArray[i] = itemCategory[i];
                }
                newArray[newArray.length-1] = catnext;
                itemCategory = newArray;                    

            System.out.print("added succesfully! Do you want to add another category?(Y/N) : ");
                String respons = input.nextLine();
                if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+----------------------------------------------------------+");
                    System.out.println("|                     ADD ITEM CATEGORY                    |");
                    System.out.println("+----------------------------------------------------------+");                    
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    manageItemCat();
                    return;                    
                }
        }

    }

    public static void manageItemCat(){
        System.out.println("+----------------------------------------------------------+");
        System.out.println("|                  MANAGE ITEM CATEGORY                    |");
        System.out.println("+----------------------------------------------------------+");

        System.out.println("[1] Add New Item Categorie         [2] Delete Item Categories");
        System.out.println("[3] Update Item Categories         [4] Stock Management      ");
        System.out.println('\n');

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();
            
            switch(option){
                case 1:
                    clearConsole();
                    addItemCat();
                    return;                                     
                case 2:
                    clearConsole();
                    deleteItemCat();
                    return;
                case 3:
                    clearConsole();
                    updateItemCat();
                    return;
                case 4:
                    clearConsole();
                    stockManagement();
                    return;                    
                default:
                    System.out.print('\n');
                    System.out.println("Enter Valid Option");
            }
        }

    }

    public static void stockManagement(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                    STOCK MANAGEMENT                     |");
        System.out.println("+---------------------------------------------------------+");

        System.out.println("[1] Manage Item Categories               [2] Add Item      ");
        System.out.println("[3] Get Item Supplier Wise               [4] View Item     ");
        System.out.println("[5] Rank Item Per Unit Price             [6] Home Page     ");
        System.out.println('\n');

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();
            //go to option and break loop
            switch(option){
                case 1:
                    clearConsole();
                    manageItemCat();
                    return;                                     
                case 2:
                    clearConsole();
                    check();
                    return;
                case 3:
                    clearConsole();
                    getItemSW();
                    return;
                case 4:
                    clearConsole();
                    viewItem();
                    return;
                case 5:
                    clearConsole();                  
                    rankItemPUP();
                    return;
                case 6:
                    clearConsole();
                    homePage();
                    return;    
                default:
                    System.out.print('\n');
                    System.out.println("Enter Valid Option");
            }
        }
    }

    public static void searchSupplier(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                      SEARCH SUPPLIER                    |");
        System.out.println("+---------------------------------------------------------+");

        outer:
        while(true){
            if(supId.length == 0){
            clearConsole();
            supplierManage();
            return;
        }
            Scanner input = new Scanner(System.in);
            System.out.print("Supplier ID   : ");
            String id = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < supId.length ; i ++){
            if(id.equals(supId[i])){                
                System.out.println("Supplier Name : "+supName[i]+'\n');                
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find supplier id. try again!\n");
            continue outer;
        }
            System.out.print("added succesfully! Do you want to add another find ?(Y/N) : ");
            String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                      SEARCH SUPPLIER                    |");
                    System.out.println("+---------------------------------------------------------+");                                      
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    supplierManage();
                    return;                    
                }

        }

    }

    public static void viewSupplier(){
        Scanner input = new Scanner(System.in);
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                      VIEW SUPPLIER                      |");
        System.out.println("+---------------------------------------------------------+");

        System.out.println("+-------------+----------------+");
        System.out.printf ("| %-11s | %-14s |\n","SUPPLIER ID","SUPPLIER NAME");
        System.out.println("+-------------+----------------+");

        for(int i = 0;i<supId.length;i++){
            System.out.printf ("| %-11s | %-14s |\n",supId[i],supName[i]);
        }
        System.out.println("+-------------+----------------+");
        System.out.print("Do you want to go supplier manage page?(Y/N) : ");
        String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                clearConsole();
                supplierManage();                    
            } else if(respons.equals("n") || respons.equals("N")){
                clearConsole();
                homePage();                                    
            }
    }

    public static void delete(int indexD){

        String[] newSupId = new String[supId.length - 1];
        String[] newSupName = new String[supName.length - 1];
        int index = 0;

        for (int i = 0; i < supId.length; i++) {
            if (i == indexD) continue;
                newSupId[index] = supId[i];
                newSupName[index] = supName[i];
                index++;
        }
        supId = newSupId;
        supName = newSupName;
    }

    public static void deleteSupplier(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                      DELETE SUPPLIER                    |");
        System.out.println("+---------------------------------------------------------+");

        outer:
        while(true){
            if(supId.length == 0){
            clearConsole();
            supplierManage();
            return;
        }
            Scanner input = new Scanner(System.in);
            System.out.print("Supplier ID   : ");
            String id = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < supId.length ; i ++){
            if(id.equals(supId[i])){
                delete(i);
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find supplier id. try again!\n");
            continue outer;
        }
            System.out.print("Delete succesfully! Do you want to delete another supplier ?(Y/N) : ");
            String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                      DELETE SUPPLIER                    |");
                    System.out.println("+---------------------------------------------------------+");                                      
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    supplierManage();
                    return;                    
                }

        }

    }

    public static void updateSupplier(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                      UPDATE SUPPLIER                    |");
        System.out.println("+---------------------------------------------------------+");

        outer:
        while(true){
            if(supId.length == 0){
            clearConsole();
            supplierManage();
            return;
        }
            Scanner input = new Scanner(System.in);
            System.out.print("Supplier ID   : ");
            String id = input.nextLine();
            boolean isFound = false;

        for(int i = 0; i < supId.length ; i ++){
            if(id.equals(supId[i])){                
                System.out.println("Supplier Name : "+supName[i]+'\n');
                System.out.print("Enter the new supplier name : ");
                String newName = input.nextLine();
                supName[i] = newName;
                isFound = false;
                break; 
            } else{
                isFound = true;
            }
        }
        if(isFound){
            System.out.println("can't find supplier id. try again!\n");
            continue outer;
        }
            System.out.print("Update succesfully! Do you want to update another supplier ?(Y/N) : ");
            String respons = input.nextLine();
            if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                      UPDATE SUPPLIER                    |");
                    System.out.println("+---------------------------------------------------------+");                                      
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    supplierManage();
                    return;                    
                }

        }
    }

    public static void addSuplier(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                      ADD SUPPLIER                       |");
        System.out.println("+---------------------------------------------------------+");

        outer :     
        while(true){
        Scanner input = new Scanner(System.in);           
            System.out.print("Supplier ID   : ");
            String idnext = input.nextLine();
            
            
                for(String id : supId) {
                    if(idnext.equals(id)) {
                        System.out.println("alredy exists. try another supplier id!\n");
                        continue outer;
                    }
                }
            

            String[] newArray1 = new String[supId.length+1];
                for(int i=0; i<supId.length; i++) {
                newArray1[i] = supId[i];
                }
                newArray1[newArray1.length-1] = idnext;
                supId = newArray1;
   
 
            System.out.print("Supplier Name : ");
            String namenext = input.nextLine(); 
            
            String[] newArray2 = new String[supName.length+1];
                for(int i=0; i<supName.length; i++) {
                newArray2[i] = supName[i];
                }
                newArray2[newArray2.length-1] = namenext;
                supName = newArray2;        

            System.out.print("added succesfully! Do you want to add another supplier?(Y/N) : ");
                String respons = input.nextLine();
                if(respons.equals("y") || respons.equals("Y")){                           
                    clearConsole();
                    System.out.println("+---------------------------------------------------------+");
                    System.out.println("|                      ADD SUPPLIER                       |");
                    System.out.println("+---------------------------------------------------------+");                    
                } else if(respons.equals("n") || respons.equals("N")){
                    clearConsole();
                    supplierManage();
                    return;                    
                }
        }

    }    

    public static void supplierManage(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                    SUPPLIER MANAGE                      |");
        System.out.println("+---------------------------------------------------------+");

        System.out.println("[1] Add Supplier                       [2] Update Supplier");
        System.out.println("[3] Delete Supplier                    [4] View Supplier  ");
        System.out.println("[5] Search Supplier                    [6] Home Page      ");
        System.out.println('\n');

        Scanner input = new Scanner(System.in);

        outer:
        while(true){
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();
            //go to option and break outer loop
            switch(option){
                case 1:
                    clearConsole();
                    addSuplier();                                        
                    return;                  
                case 2:
                    clearConsole();
                    updateSupplier();
                    return;
                case 3:
                    clearConsole();
                    deleteSupplier();
                    return;
                case 4:
                    clearConsole();
                    viewSupplier();
                    return;
                case 5:
                    clearConsole();              
                    searchSupplier();
                    return;
                case 6:
                    clearConsole();
                    homePage();
                    return;    
                default:
                    System.out.print('\n');
                    System.out.println("Enter Valid Option");
            }
        }
        


    }

    public static void exitSystem(){
        System.out.println("----------------------");
        System.out.println("(program exited with code :0)");
        System.out.println("Press return to continue");
        System.exit(0);
        return;
    }

    public static void credentialManage(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                  CREDENTIAL MANAGE                      |");
        System.out.println("+---------------------------------------------------------+");

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.print("Please enter the user name to verify it's you : ");
            String usr = input.nextLine();
            if(usr.equals(user)){
                System.out.println("Hey "+ user);
                while(true){                    
                    System.out.print("Enter your current password : ");
                    String pass = input.nextLine();
                    if(pass.equals(password)){
                        System.out.print("Enter your new password : ");
                        String newPass = input.nextLine();
                        System.out.print("Password change succesfully! Do you want to go home page?(Y/N) : ");
                        char respons = input.next().charAt(0);
                        if(respons == 'y' || respons == 'Y'){                           
                            password = newPass;
                             clearConsole();
                             homePage();                                                        
                        }
                        if(respons == 'n' || respons == 'N'){                           
                            password = newPass;
                             clearConsole();
                             loging();                                                        
                        }                        
                    } else{
                        System.out.println("incorrect password. try again!\n");
                    }

                }
            } else{
                System.out.println("invalid user name. try again! \n");
            }
        }      

    }

    public static void homePage(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|         WELCOME TO IJSE STOCK MANAGEMENT SYSTEM         |");
        System.out.println("+---------------------------------------------------------+");
        

        System.out.println("[1] Change the Credentials             [2] Supplier Manage");
        System.out.println("[3] Stock Manage                       [4] Log out       ");
        System.out.println("[5] Exit the system");
        System.out.println('\n');

        Scanner input = new Scanner(System.in);

        outer:
        while(true){
            System.out.print("Enter an option to continue > ");
            int option = input.nextInt();
            //go to option and break outer loop
            switch(option){
                case 1:
                    clearConsole();
                    credentialManage();                    
                    break outer;                  
                case 2:
                    clearConsole();
                    supplierManage();
                    break outer;
                case 3:
                    clearConsole();
                    stockManagement();
                    break outer;
                case 4:
                    clearConsole();
                    loging();
                    break outer;
                case 5:
                    clearConsole();
                    exitSystem();
                    break outer;
                default:
                    System.out.print('\n');
                    System.out.println("Enter Valid Option");
            }
        }
    }

    public static void loging(){
        System.out.println("+---------------------------------------------------------+");
        System.out.println("|                     LOGING PAGE                         |");
        System.out.println("+---------------------------------------------------------+");

        Scanner input = new Scanner(System.in);

        while(true){
            System.out.print("User Name : ");
            String usr = input.nextLine();
            
            if(usr.equals(user)){
                System.out.print('\n');
                while(true){
                    System.out.print("Password : ");
                    String pass = input.nextLine();
                    if(pass.equals(password)){
                        clearConsole();
                        homePage();                                           
                        } else {
                        System.out.println("password is incorrect. please try again!\n");
                            }
                        } 
                
            } else{
                System.out.println("user name is invalid.please try again!\n");
            }           
        }
    }

    private final static void clearConsole() {
        final String os = System.getProperty("os.name");
        try {
            if (os.equals("Linux")) {
                System.out.print("\033\143");
            } else if (os.equals("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            System.err.println(e.getMessage());
            }
    }

    public static void main(String[] args){        
        loging();                
    }
}
