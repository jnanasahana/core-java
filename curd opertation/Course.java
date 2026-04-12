class Course {

    String technologyNames[] = new String[15];
    int index;

    public boolean addtechnologyNames(String tech) {

        boolean isAdded = false;

        if (index < technologyNames.length) {

            if (tech != null && !tech.isEmpty()) {
                technologyNames[index++] = tech;
                isAdded = true;
            } else {
                System.out.println("Technology is invalid");
            }

        } else {
            System.out.println("Course list is full...");
        }

        return isAdded;
    }

    public void getCourseDetails() {
        for (String tech : technologyNames) {
            System.out.println(tech);
        }
    }
}