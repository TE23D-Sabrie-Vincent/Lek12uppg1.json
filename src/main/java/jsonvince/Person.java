package jsonvince;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Set;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Person {
    
    private String namn;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Person))
            return false;
        Person p = (Person) o;
        return namn.equals(p.namn);
    }

    @Override
    public int hashCode() {
        return namn.hashCode();
    }

    public static Set<Person> laddaPersoner(Gson gson, String filnamn) throws IOException {
        String json = Files.readString(Paths.get(filnamn));

        return gson.fromJson(json, new TypeToken<Set<Person>>() {
        }.getType());
    }

    public static void sparaTillJson(Gson gson, Set<Person> lista, String filnamn) throws IOException {
        String json = gson.toJson(lista);
        Files.writeString(Paths.get(filnamn), json);
    }
}
