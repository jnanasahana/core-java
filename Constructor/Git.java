class Git {
	
	int gitId;
	String gitName;
	Repository repository;
	
	Git(){
		
	}
	
	Git(int gitId, String gitName, Repository repository){
		this.gitId = gitId;
		this.gitName = gitName;
		this.repository = repository;
	}
	
	public void getGitDetails(){
		
		System.out.println("Git ID:"+ gitId);
		System.out.println("Git Names:"+ gitName);
		
		repository.getRepositoryDetails();
	}
	
	public void createRepository(Repository repository){
		this.repository = repository;
	}
}