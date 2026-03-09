package App;

import Controlador.Implementaciones.DuenioController;
import Controlador.Implementaciones.MascotaController;
import Controlador.Implementaciones.VeterinarioController;
import Modelo.Implementaciones.Duenio;
import Modelo.Implementaciones.Mascota;
import Modelo.Implementaciones.Veterinario;
import Vista.Menu;

public class Main {
    public static void main(String[] args) {
        MascotaController mascotaController=new MascotaController();
        DuenioController duenioController=new DuenioController();
        VeterinarioController veterinarioController=new VeterinarioController();

        Duenio d1=new Duenio("d1","111","111");
        Duenio d2=new Duenio("d2","222","222");

        duenioController.insertarDuenio(d1);
        duenioController.insertarDuenio(d2);

        Mascota m1=new Mascota("m1","aaa","aaa",1,1);
        Mascota m2=new Mascota("m2","bbb","bbb",2,2);

        mascotaController.insertarM(m1);
        mascotaController.insertarM(m2);



        Veterinario v1=new Veterinario("v1","v1","v1");
        Veterinario v2=new Veterinario("v2","v2","v2");

        veterinarioController.ingresarV(v1);
        veterinarioController.ingresarV(v2);

        Menu m=new Menu();
        m.menu();



    }
}