package EJ_3;

import java.security.Permission;

public class Main {
    public static void main(String[] args) {

        Sparrow sparrow=new Sparrow();

        sparrow.soy();
        sparrow.volar();

        Pinguino pinguino=new Pinguino();

        pinguino.soy();
        pinguino.nadar();

    }
}
