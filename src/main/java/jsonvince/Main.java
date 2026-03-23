package jsonvince;

import java.util.*;
// import java.nio.file.*;
import java.io.IOException;
import com.google.gson.*;
// import com.google.gson.reflect.TypeToken;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();

        try {
            Set<Person> medlemmar = Person.laddaPersoner(gson, "medlemmar.json");
            Set<Person> fHjalpen = Person.laddaPersoner(gson, "f_hjälpen.json");
            Set<Person> avstangda = Person.laddaPersoner(gson, "avstängda.json");
            Set<Person> besokande = Person.laddaPersoner(gson, "besökande.json");

            // DEL A
            Set<Person> resultatA = new HashSet<>(medlemmar);
            resultatA.retainAll(fHjalpen);

            System.out.println("Antal säkerhetsansvariga: " + resultatA.size());

            Person.sparaTillJson(gson, resultatA, "medlemmar_f_hjalp.json");

            // DEL B 
            Set<Person> deltagare = new HashSet<>(medlemmar);
            deltagare.addAll(besokande);
            deltagare.removeAll(avstangda);

            System.out.println("Antal deltagare: " + deltagare.size());

            Person.sparaTillJson(gson, deltagare, "deltagare.json");

        } catch (IOException e) {
            System.out.println("Fel vid läsning/skrivning av fil: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ett oväntat fel uppstod: " + e.getMessage());
        }
    }
}