import java.sql.*;
public class App{
    public static void main(String[] args) {
        try {
            //Class.forName("org.postgresql.Driver");
            Connection c;
            c=DriverManager.getConnection("jdbc:postgresql://localhost:5432/demodb","postgres","Rajveer747035");
            Statement s;
            s=c.createStatement();
            ResultSet r;
            String Ename,dob,Cname,Sname,emp_id;
            int city_code,salary,Scode;
            char gender;
            r=s.executeQuery("select employee.emp_id,employee.name as \"Employee name\",employee.date_of_birth,employee.city_code,employee.gender,employee.salary,city.name as\"City name\",city.state_code,state.name from employee inner join city on employee.city_code=city.code inner join state on city.state_code=state.code");
            while(r.next()){
                emp_id = r.getString("emp_id").trim();
                Ename = r.getString("Employee name").trim();
                dob = r.getString("Date_of_birth").trim();
                city_code = r.getInt("city_code");
                gender = r.getString("gender").charAt(0);
                salary = r.getInt("salary");
                Cname = r.getString("City Name").trim();
                Scode = r.getInt("state_code");
                Sname = r.getString("name").trim();

                System.out.println(emp_id+","+Ename+","+dob+","+city_code+","+gender+","+salary+","+Cname+","+Scode+","+Sname);

            }
            r.close();
            s.close();
            c.close();

        }/*catch(ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }*/catch(SQLException sqlException){
            System.out.println(sqlException.getMessage());
        }
    }
}