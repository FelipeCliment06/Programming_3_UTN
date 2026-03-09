package Ej_1.Modelo.Implementaciones;

import Ej_1.Modelo.Interfaces.Icontacto;

import java.util.Objects;

public class Contacto  implements Icontacto {
    private String nombre;
    private String numero;


    public Contacto(String nombre, String numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    @Override
    public String getNumero() {
        return numero;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Contacto contacto = (Contacto) o;
        return Objects.equals(numero, contacto.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numero);
    }

    @Override
    public String toString() {
        return "Contacto{" +
                "nombre='" + nombre + '\'' +
                ", numero='" + numero + '\'' +
                '}';
    }
}
