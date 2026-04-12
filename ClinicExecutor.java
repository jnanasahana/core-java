class ClinicExecutor {
    public static void main(String[] args) {

        Clinic clinic = new Clinic();
        clinic.clinicId = 1;
        clinic.clinicNames = "Sri Clinic";
        clinic.clinicType = "Multi Speciality";
        clinic.clinicLocation = "RR Nagar";

        Doctor doctor = new Doctor();
		clinic.doctor = doctor;
        doctor.doctorId = 101;
        doctor.doctorName = "Srinivas";
        doctor.doctorspecailation = "Neuro";
        doctor.doctorfeestrut = 800;

        clinic.getClinicDetails();
    }
}