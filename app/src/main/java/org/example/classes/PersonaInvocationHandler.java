package org.example.classes;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class PersonaInvocationHandler implements InvocationHandler {


    private  Persion persion;

    public  PersonaInvocationHandler(Persion persion) {
        this.persion = persion;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("hiii");
        return null;
    }


}
