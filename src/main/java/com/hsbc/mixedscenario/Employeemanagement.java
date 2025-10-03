package com.hsbc.mixedscenario;

import java.util.HashMap;
import java.util.Map;

public class Employeemanagement {
    Map<Integer,Employee> employee=new HashMap<>();
    public void addemployee(Object object,Integer id) throws Exception {
        if(object instanceof Developer || object instanceof Manager || object instanceof Intern){
            if(employee.containsKey(id)){
                throw new Exception("Employee already exsist");
            }


            employee.put(id, (Employee) object);

        }else {
            throw new IllegalArgumentException("Invalid exception");
        }
    }
    public Employee getEmployee(int id){
        return  employee.get(id);

    }
}
