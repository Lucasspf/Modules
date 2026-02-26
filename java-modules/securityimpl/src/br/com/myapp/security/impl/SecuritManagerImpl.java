package br.com.myapp.security.impl;

import br.com.myapp.security.SecuritManager;
import java.io.IOException;
import java.io.InputStream;

public class SecuritManagerImpl  implements SecuritManager {

    @Override
    public boolean authenticate(String username, String password) {
        //return Objects.equals(username,"A") && Objects.equals(password,"B");

        try  (InputStream in = getClass().getResourceAsStream("/credentials.json")){
                new Gson()
        }catch(IOException e){
            e.printStackTrace();
            return false;
        }

    }
}
