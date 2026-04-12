class UniExecutor {
    public static void main(String[] args) {
        University u = new University();
        Department d = new Department();
        d.deptName = "Computer Science"; 
		d.totalFaculty = 45; 
		d.building = "Hall-A";
        u.uniName = "Stanford"; 
		u.location = "California"; 
		u.primaryDept = d;
        u.getUniDetails();
    }
}