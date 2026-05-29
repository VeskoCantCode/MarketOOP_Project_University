package org.informatics.data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public class Cashier implements Serializable {
    private final String id;
    private String name;
    private BigDecimal salary;

    public Cashier(String name, BigDecimal salary){
        this.id = "CSH_" + UUID.randomUUID();
        setSalary(salary);
        setName(name);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        if(salary.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Salary must be positive");
        }
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Cashier{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
