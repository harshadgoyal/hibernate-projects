package entities;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {
	
	@Id
	private int EId;
	private String EName;
	private int ESalary;
	private String EDept;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(int eId, String eName, int eSalary, String eDept) {
		super();
		EId = eId;
		EName = eName;
		ESalary = eSalary;
		EDept = eDept;
	}
	public int getEId() {
		return EId;
	}
	public void setEId(int eId) {
		EId = eId;
	}
	public String getEName() {
		return EName;
	}
	public void setEName(String eName) {
		EName = eName;
	}
	public int getESalary() {
		return ESalary;
	}
	public void setESalary(int eSalary) {
		ESalary = eSalary;
	}
	public String getEDept() {
		return EDept;
	}
	public void setEDept(String eDept) {
		EDept = eDept;
	}
	@Override
	public String toString() {
		return "Employee [EId=" + EId + ", EName=" + EName + ", ESalary=" + ESalary + ", EDept=" + EDept + "]";
	}
	
}
