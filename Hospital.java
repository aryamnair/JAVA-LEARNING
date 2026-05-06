public class Hospital{
    public static void main(String[]args)
{

Patient annie = new Patient();
Patient moly = new Patient();

Doctorassigned d1 = new Doctorassigned();



d1.setDoctorname("James");
d1.setMedications("Paracetamol");


/*annie.tockenid= 1;
annie.patientname="annie";
annie.Gender="Female";
annie.age = 50;

moly.tockenid= 2;
moly.patientname="moly";
moly.Gender="Female";
moly.age = 65;*/


annie.settockenid(1);
annie.setpatientname("annie");
annie.setgender("Female"); 
annie.setage(50);


moly.settockenid(2);
moly.setpatientname("moly");
moly.setgender("Female");
moly.setage(65);

        System.out.println(annie.tockenid);
        System.out.println(annie.patientname);
        System.out.println(annie.Gender);
        System.out.println(annie.age);
        /*System.out.println(annie.department);*/
        

        System.out.println(moly.tockenid);
        System.out.println(moly.patientname); 
        System.out.println(moly.Gender);
        System.out.println(moly.age);
       /* System.out.println(moly.department);*/
      
    

    System.out.println("Doctorname:" + d1.Doctorname);
    System.out.println("Medications:" + d1.Medications);
    }
}