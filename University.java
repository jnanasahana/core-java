class University {
    String uniName;
    String location;
    Department primaryDept;

    public void getUniDetails() {
        System.out.println("University: " + uniName);
		System.out.println("Location Details is" + location);
        primaryDept.getDeptDetails();
    }
}
