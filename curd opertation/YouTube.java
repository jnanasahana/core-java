class YouTube {
    String videoTitleNames[] = new String[15];
    int index;

    public boolean addvideoTitleNames(String v) {
        boolean isAdded = false;
        if (index < videoTitleNames.length) {
            if (v != null && !v.isEmpty()) {
                videoTitleNames[index++] = v;
                isAdded = true;
            } else 
				System.out.println("Video invalid");
        } else 
			System.out.println("YouTube full...");
        return isAdded;
    }

    public void getYouTubeDetails() {
        for (String v : videoTitleNames) 
			System.out.println(v);
    }
}