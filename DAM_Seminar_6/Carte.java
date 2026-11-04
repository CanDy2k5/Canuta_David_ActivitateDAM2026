package com.example.myapplication;
import java.io.Serializable;
import android.os.Parcel;
import android.os.Parcelable;
public class Carte implements Parcelable {
    private String titlu;
    private String autor;
    private int numarPagini;
    private boolean citita;
    private String format;
    private String gen;
    private float evaluare;
    private boolean disponibila;

    public Carte(String titlu, String autor, int numarPagini,
                 boolean citita, String format, String gen,
                 float evaluare, boolean disponibila) {

        this.titlu = titlu;
        this.autor = autor;
        this.numarPagini = numarPagini;
        this.citita = citita;
        this.format = format;
        this.gen = gen;
        this.evaluare = evaluare;
        this.disponibila = disponibila;
    }

    public void afisare() {
        System.out.println("Titlu: " + titlu);
        System.out.println("Autor: " + autor);
        System.out.println("Numar pagini: " + numarPagini);
        System.out.println("Citita: " + citita);
        System.out.println("Format: " + format);
        System.out.println("Gen: " + gen);
        System.out.println("Evaluare: " + evaluare);
        System.out.println("Disponibila: " + disponibila);
    }


    @Override
    public String toString() {
        return "Titlu: " + titlu +
                " Autor: " + autor +
                " Numar pagini: " + numarPagini +
                "\nCitita: " + citita +
                " Format: " + format +
                "\nGen: " + gen +
                " Evaluare: " + evaluare +
                "\nDisponibila: " + disponibila;
    }


    public String getTitlu() {
        return titlu;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumarPagini() {
        return numarPagini;
    }

    public boolean isCitita() {
        return citita;
    }

    public String getFormat() {
        return format;
    }

    public String getGen() {
        return gen;
    }

    public float getEvaluare() {
        return evaluare;
    }

    public boolean isDisponibila() {
        return disponibila;
    }


    protected Carte(Parcel in) {
        titlu = in.readString();
        autor = in.readString();
        numarPagini = in.readInt();
        citita = in.readByte() != 0;
        format = in.readString();
        gen = in.readString();
        evaluare = in.readFloat();
        disponibila = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(titlu);
        dest.writeString(autor);
        dest.writeInt(numarPagini);
        dest.writeByte((byte) (citita ? 1 : 0));
        dest.writeString(format);
        dest.writeString(gen);
        dest.writeFloat(evaluare);
        dest.writeByte((byte) (disponibila ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Carte> CREATOR = new Creator<Carte>() {
        @Override
        public Carte createFromParcel(Parcel in) {
            return new Carte(in);
        }

        @Override
        public Carte[] newArray(int size) {
            return new Carte[size];
        }
    };

}

