package co.edu.uniquindio.poo;


public class App {
    public static void main(String[] args) {

        // recorrer lista de forma recursiva
       // int[] lista = {1,2,3,4,5,77,7,8,9,2,5,8,6,3,4,1,5};
        int[] lista = {};
        recorrer(lista, 0);

        // recorrer matriz

        int[][] matriz =    {{1,2,3},
                            {4,5,6},
                            {7,8,9}};

        recorrerMatrizX(matriz,0,0);

        //recorrer determinante
        recorrerDeterminante(matriz,0,0);

    }
    
  

    // lista para recorrer de manera recursiva
    public static void recorrer(int[] i, int iterable){

        if (i.length == iterable +1 ){
            System.out.println(i[iterable]);
            System.out.println("endlist");
            return;
        }

        if (i.length == 0){
            System.out.println("is null");
            return;
        }

        System.out.println(i[iterable]);
        recorrer(i, iterable+1);
    }
    // para recorrer los puestos de una matriz
    private static void recorrerMatrizX(int[][] matriz, int x, int y) {
        if(matriz.length == x ){
            System.out.println("end matrix");
            return;
        }
        recorrerMatrizY(matriz, x, y);

    }

    private static void recorrerMatrizY(int[][] matriz,int x,int y) {

        if (matriz.length == x | matriz[x].length == y ){
            return;
        }
         
        if (matriz[x].length == y+1){
            //System.out.println("-->");
            System.out.println(matriz[x][y]);
            recorrerMatrizX(matriz, x+1, 0);
            return;
        }
        System.out.println(matriz[x][y]);
        recorrerMatrizY(matriz, x, y+1);
    }

    // recorrer determinante

    private static void recorrerDeterminante(int[][] matriz, int i, int j) {
        
       if(matriz.length == i | matriz[1].length == j){
        return;
       }

       System.out.println(matriz[i][j]);
       recorrerDeterminante(matriz, i+1, j+1);
    }
    
}
