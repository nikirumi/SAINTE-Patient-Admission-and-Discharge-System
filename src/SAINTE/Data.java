package SAINTE;


class patientData {
//private String Patient_ID;
private String P_Fname;
private String P_Mname;
private String P_Lname;
private String P_Age;
private String P_CityOrMunicipality;
private String P_Province;
private String P_Barangay;
private String P_Street;
private String P_Birthdate;
private String P_ContactNumber;
private String P_Sex;

// GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    /*public String getPatient_ID() {
        return Patient_ID;
    }*/

    /*patientData (String P_Fname, String P_Mname, String P_Lname, String P_CityOrMunicipality, String P_Province, String P_Barangay, String P_Street, String P_Birthdate, String P_ContactNumber, String P_Sex) {
        
         P_Fname = this.P_Fname;
         P_Mname = this.P_Mname;
         P_Lname = this.P_Lname;
         P_CityOrMunicipality = this.P_CityOrMunicipality;
         P_Province = this.P_Province;
         P_Barangay = this.P_Barangay;
         P_Street = this.P_Street;
         P_Birthdate = this.P_Birthdate;
         P_ContactNumber = this.P_ContactNumber;
         P_Sex = this.P_Sex;
        
    }*/

    public String getP_Fname() {
        return P_Fname;
    }

    public String getP_Mname() {
        return P_Mname;
    }

    public String getP_Lname() {
        return P_Lname;
    }

    public String getP_Age() {
        return P_Age;
    }
    
    public String getP_CityOrMunicipality() {
        return P_CityOrMunicipality;
    }

    public String getP_Province() {
        return P_Province;
    }

    public String getP_Barangay() {
        return P_Barangay;
    }

    public String getP_Street() {
        return P_Street;
    }

    public String getP_Birthdate() {
        return P_Birthdate;
    }

    public String getP_ContactNumber() {
        return P_ContactNumber;
    }

    public String getP_Sex() {
        return P_Sex;
    }

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    /*public void setPatient_ID(String Patient_ID) {
        this.Patient_ID = Patient_ID;
    }*/

    public void setP_Fname(String P_Fname) {
        this.P_Fname = P_Fname;
    }

    public void setP_Mname(String P_Mname) {
        this.P_Mname = P_Mname;
    }

    public void setP_Lname(String P_Lname) {
        this.P_Lname = P_Lname;
    }

    public void setP_Age(String P_Age) {
        this.P_Age = P_Age;
    }
    
    public void setP_CityOrMunicipality(String P_CityOrMunicipality) {
        this.P_CityOrMunicipality = P_CityOrMunicipality;
    }

    public void setP_Province(String P_Province) {
        this.P_Province = P_Province;
    }

    public void setP_Barangay(String P_Barangay) {
        this.P_Barangay = P_Barangay;
    }

    public void setP_Street(String P_Street) {
        this.P_Street = P_Street;
    }

    public void setP_Birthdate(String P_Birthdate) {
        this.P_Birthdate = P_Birthdate;
    }

    public void setP_ContactNumber(String P_ContactNumber) {
        this.P_ContactNumber = P_ContactNumber;
    }

    public void setP_Sex(String P_Sex) {
        this.P_Sex = P_Sex;
    }
      
  
}

class emergencyContact
{
//private String Patient_ID;
private String EC_Fname;
private String EC_Mname;
private String EC_Lname;
private String EC_ContactNumber;
private String RelationshipToPatient;

// GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getEC_Fname() {
        return EC_Fname;
    }

    public String getEC_Mname() {
        return EC_Mname;
    }

    public String getEC_Lname() {
        return EC_Lname;
    }

    public String getEC_ContactNumber() {
        return EC_ContactNumber;
    }

    public String getRelationshipToPatient() {
        return RelationshipToPatient;
    }

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setEC_Fname(String EC_Fname) {
        this.EC_Fname = EC_Fname;
    }

    public void setEC_Mname(String EC_Mname) {
        this.EC_Mname = EC_Mname;
    }

    public void setEC_Lname(String EC_Lname) {
        this.EC_Lname = EC_Lname;
    }

    public void setEC_ContactNumber(String EC_ContactNumber) {
        this.EC_ContactNumber = EC_ContactNumber;
    }

    public void setRelationshipToPatient(String RelationshipToParent) {
        this.RelationshipToPatient = RelationshipToParent;
    }
    
}


class employeeData {

private String Employee_ID;
private String E_Fname;
private String E_Mname;
private String E_Lname;
private String E_EmployeeType;
    
// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setEmployee_ID(String Employee_ID) {
        this.Employee_ID = Employee_ID;
    }

    public void setE_Fname(String E_Fname) {
        this.E_Fname = E_Fname;
    }

    public void setE_Mname(String E_Mname) {
        this.E_Mname = E_Mname;
    }

    public void setE_Lname(String E_Lname) {
        this.E_Lname = E_Lname;
    }

    public void setE_EmployeeType(String E_EmployeeType) {
        this.E_EmployeeType = E_EmployeeType;
    }

  // GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getEmployee_ID() {
        return Employee_ID;
    }
    
    public String getE_Fname() {
        return E_Fname;
    }

    public String getE_Mname() {
        return E_Mname;
    }

    public String getE_Lname() {
        return E_Lname;
    }

    public String getE_EmployeeType() {
        return E_EmployeeType;
    } 
    
}

class doctorData extends employeeData {
//private String D_EmployeeID;
private String Specialization;

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setSpecialization(String Specialization) {
        this.Specialization = Specialization;
    }

  // GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getSpecialization() {
        return Specialization;
    }

}

class nurseData extends employeeData {
//private String N_EmployeeID;
private String Certification;

// GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getCertification() {
        return Certification;
    }
    
// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setCertification(String Certification) {
        this.Certification = Certification;
    }
  
}


class assistanceData {
    
//private String PatientID;
//private String N_employeeID;
private String AssistanceType;
private String AssistanceDate;

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setAssistanceType(String AssistanceType) {
        this.AssistanceType = AssistanceType;
    }

    public void setAssistanceDate(String AssistanceDate) {
        this.AssistanceDate = AssistanceDate;
    }

 // GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getAssistanceType() {
        return AssistanceType;
    }

    public String getAssistanceDate() {
        return AssistanceDate;
    } 

}


class admissionData {
    
//private String AdmissionID;
private String D_EmployeeID;
private String BedID;
private String RoomID;
private String Patient_ID;
private String AdmissionType;
private String AdmissionStatus;
private String AdmissionDateTime;
private String DischargeDateTime;

// GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getD_EmployeeID() {
        return D_EmployeeID;
    }

    public String getBedID() {
        return BedID;
    }

    public String getRoomID() {
        return RoomID;
    }

    public String getPatient_ID() {
        return Patient_ID;
    }

    public String getAdmissionType() {
        return AdmissionType;
    }

    public String getAdmissionStatus() {
        return AdmissionStatus;
    }

    public String getAdmissionDateTime() {
        return AdmissionDateTime;
    }

    public String getDischargeDateTime() {
        return DischargeDateTime;
    }

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setD_EmployeeID(String D_EmployeeID) {
        this.D_EmployeeID = D_EmployeeID;
    }

    public void setBedID(String BedID) {
        this.BedID = BedID;
    }

    public void setRoomID(String RoomID) {
        this.RoomID = RoomID;
    }

    public void setPatient_ID(String Patient_ID) {
        this.Patient_ID = Patient_ID;
    }

    public void setAdmissionType(String AdmissionType) {
        this.AdmissionType = AdmissionType;
    }

    public void setAdmissionStatus(String AdmissionStatus) {
        this.AdmissionStatus = AdmissionStatus;
    }

    public void setAdmissionDateTime(String AdmissionDateTime) {
        this.AdmissionDateTime = AdmissionDateTime;
    }

    public void setDischargeDateTime(String DischargeDateTime) {
        this.DischargeDateTime = DischargeDateTime;
    }

    void setDiagnosis(String text) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getDiagnosis() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}


class roomData {
    
private String RoomID;
private String RoomType;
private String RoomCapacity;
private String RoomStatus;

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setRoomID(String RoomID) {
        this.RoomID = RoomID;
    }

    public void setRoomType(String RoomType) {
        this.RoomType = RoomType;
    }

    public void setRoomCapacity(String RoomCapacity) {
        this.RoomCapacity = RoomCapacity;
    }

    public void setRoomStatus(String RoomStatus) {
        this.RoomStatus = RoomStatus;
    }

    
// GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getRoomID() {
        return RoomID;
    }

    public String getRoomType() {
        return RoomType;
    }

    public String getRoomCapacity() {
        return RoomCapacity;
    }

    public String getRoomStatus() {
        return RoomStatus;
    }
    
}

class bedData {
    
private String BedID;
private String BedStatus;
private String RoomID;

// SETTER METHODS   SETTER METHODS  SETTER METHODS  SETTER METHODS  SETTER METHODS
    public void setBedID(String BedID) {
        this.BedID = BedID;
    }

    public void setBedStatus(String BedStatus) {
        this.BedStatus = BedStatus;
    }

    public void setRoomID(String RoomID) {
        this.RoomID = RoomID;
    }

  // GETTER METHODS   GETTER METHODS  GETTER METHODS  GETTER METHODS  GETTER METHODS
    public String getBedID() {
        return BedID;
    }

    public String getBedStatus() {
        return BedStatus;
    }

    public String getRoomID() {
        return RoomID;
    }
    
}

public class Data {
    
    /*  Emergency contact logic
     if (ecCheck == true) {
                                  
                                  if (emergencyContactChecker() == true) {
                                      
                                            if (tfE_MIDDLENAME.getText().equals("Enter Middle Name"))
                                            {
                                                
                                            }
                                            
                                            else {
                                                
                                            }
                                     
                                  }
                                  else {
                                    
                                         JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                          return;
                                    
                                      }
                              }
                              
                              else {
                                  
                                    }
    
    
    
    */
    
    
    
}